package com.akrishtyadav.vercelDeployService.service;

import com.akrishtyadav.vercelDeployService.util.BuildProject;
import com.akrishtyadav.vercelDeployService.util.DownloadS3Folder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class VercelDeployQueueConsumer {

    @Autowired
    private DownloadS3Folder downloadS3Folder;

    @Autowired
    private BuildProject buildProject;

    private static final String QUEUE_NAME = "build-queue";

    private final StringRedisTemplate redis;

    public VercelDeployQueueConsumer(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @Scheduled(fixedDelay = 1000) // checks Redis every 1 second
    public void consume() {

        String id = redis.opsForList().rightPop(QUEUE_NAME);

        if (id == null) {
            return; // Queue has no message
        }

        try {
            log.info("Received Redis queue message: {}", id);

            DownloadS3Folder.download("cloned-repositories/"+id+"/");

            BuildProject.buildProject(id);

            // vercelDeployService.deploy(message);

        } catch (Exception exception) {
            log.error("Vercel deployment failed for message: {}", id, exception);

            // Optional: put it back for retry
//            redis.opsForList().rightPush(QUEUE_NAME, id);
        }

    }
}
