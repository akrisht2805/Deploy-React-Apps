package com.akrishtyadav.vercelDeployService.util;

import org.springframework.stereotype.Component;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class DownloadS3Folder {

    private static final String ACCESS_ID_KEY = "182ec44518ce83a90b1433821192b0b0";
    private static final String SECRATE_ACCESS_KEY = "729161fbc80b2fd599fe76d02b34051c8f2226e7c62d58a34d50fbe7da8834bb";
    private static final String ENDPOINT = "https://25dd973b6f769a8d87f035f89f084f8e.r2.cloudflarestorage.com";
    private static final String BUCKET = "vercel";

    static final S3Client s3Client = S3Client.builder()
            .endpointOverride(URI.create(ENDPOINT))
            .credentialsProvider(StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(ACCESS_ID_KEY, SECRATE_ACCESS_KEY)
            ))
            .region(Region.of("apac"))
            .build();


    public static void download(String prefixString) {

        s3Client.listObjectsV2Paginator(ListObjectsV2Request.builder()
                        .bucket(BUCKET)
                        .prefix(prefixString)
                        .build())
                .contents()
                .forEach(s3Object -> {
                    String key = s3Object.key();

                    if (key.endsWith("/")) {
                        return;
                    }

                    Path currentDirectory = Paths.get(System.getProperty("user.dir"));
                    Path localFile = currentDirectory.resolve(key).normalize();

                    if (!localFile.startsWith(currentDirectory)) {
                        throw new IllegalArgumentException("Invalid S3 key: " + key);
                    }

                    try {
                        Files.createDirectories(localFile.getParent());

                        s3Client.getObject(
                                request -> request
                                        .bucket(BUCKET)
                                        .key(key),
                                ResponseTransformer.toFile(localFile)
                        );


                    } catch (IOException exception) {
                        throw new RuntimeException(
                                "Failed to download file: " + key,
                                exception
                        );
                    }
                });
    }
}
