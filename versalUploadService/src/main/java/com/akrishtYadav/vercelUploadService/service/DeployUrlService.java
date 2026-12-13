package com.akrishtYadav.vercelUploadService.service;
import com.akrishtYadav.vercelUploadService.exception.RepositoryCloneException;
import com.akrishtYadav.vercelUploadService.redis.RedisService;
import com.akrishtYadav.vercelUploadService.utils.GenerateId;
import com.akrishtYadav.vercelUploadService.utils.GetAllFiles;
import com.akrishtYadav.vercelUploadService.utils.UploadFiles;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.jgit.api.Git;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

@Slf4j
@Service
public class DeployUrlService {

    @Autowired
    private GenerateId generateId;

    @Autowired
    private GetAllFiles getAllFiles;

    @Autowired
    private UploadFiles uploadFiles;

    @Autowired
    private RedisService redisService;

    public String deployURL(String repoUrl) {

        log.info("Id generation started for repoUrl: {}", repoUrl);
        String id = generateId.generateId();
        log.info("Id generated for repoUrl: {}", id);

        try {
            log.info("Deploying repoUrl: {}", repoUrl);
            Git.cloneRepository().setURI(repoUrl).setDirectory(new File(
                    System.getProperty("user.dir"),
                    "cloned-repositories/" + id
            )).call();
            log.info("URL cloned successfully : {}", repoUrl);
        }catch(Exception e) {
            log.error("Repository cloning failed for repoUrl: {}", repoUrl);
            throw new RepositoryCloneException("Repository cloning failed " + repoUrl, e);
        }

        Path basePath = Paths.get(System.getProperty("user.dir"));


        ArrayList<String> files = getAllFiles.getAllFiles( System.getProperty("user.dir")+"/cloned-repositories/" + id);

        log.info("Started files upload on S3.");
        for(String file : files) {
            uploadFiles.upload(basePath.relativize(Paths.get(file)).toString(), file);
        }
        log.info("URL files uploaded on S3.");


        log.info("Pushing id to redis queue for id : {}",id);
        redisService.save(id);
        log.info("Pushed id to redis queue for id : {}",id);

        return id;
    }

}
