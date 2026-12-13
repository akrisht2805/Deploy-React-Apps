package com.akrishtYadav.vercelUploadService.utils;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.net.URI;

@Component
public class UploadFiles {

    private static final String ACCESS_ID_KEY = "182ec44518ce83a90b1433821192b0b0";
    private static final String SECRATE_ACCESS_KEY = "729161fbc80b2fd599fe76d02b34051c8f2226e7c62d58a34d50fbe7da8834bb";
    private static final String ENDPOINT = "https://25dd973b6f769a8d87f035f89f084f8e.r2.cloudflarestorage.com";
    private static final String BUCKET = "vercel";

    final S3Client s3Client = S3Client.builder()
            .endpointOverride(URI.create(ENDPOINT))
            .credentialsProvider(StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(ACCESS_ID_KEY, SECRATE_ACCESS_KEY)
            ))
            .region(Region.of("apac"))
            .build();

    public void upload(String fileName, String locaFileName) {

        File file = new File(locaFileName);
        PutObjectRequest request = PutObjectRequest.builder().bucket(BUCKET).key(fileName).build();

        s3Client.putObject(request, RequestBody.fromFile(file));
    }

}
