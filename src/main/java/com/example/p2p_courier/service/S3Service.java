package com.example.p2p_courier.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.InputStream;
import java.util.UUID;

@Service
public class S3Service {

    private final S3Client s3;
    private final String bucket;

    public S3Service(@Value("${aws.s3.region}") String region,
                     @Value("${aws.s3.bucket}") String bucket,
                     @Value("${aws.s3.access-key}") String accessKey,
                     @Value("${aws.s3.secret-key}") String secretKey) {
        this.bucket = bucket;
        this.s3 = S3Client.builder()
                          .region(Region.of(region))
                          .credentialsProvider(StaticCredentialsProvider.create(AwsBasicCredentials.create(accessKey, secretKey)))
                          .endpointOverride(java.net.URI.create("http://localhost:4566")) // localstack endpoint
                          .build();
    }

    public String upload(String filename, InputStream input, long size, String contentType) {
        String key = UUID.randomUUID() + "-" + filename;
        PutObjectRequest request = PutObjectRequest.builder()
                                                   .bucket(bucket)
                                                   .key(key)
                                                   .contentType(contentType)
                                                   .build();
        s3.putObject(request, software.amazon.awssdk.core.sync.RequestBody.fromInputStream(input, size));
        return key;
    }

    public byte[] download(String key) {
        GetObjectRequest request = GetObjectRequest.builder().bucket(bucket).key(key).build();
        return s3.getObjectAsBytes(request).asByteArray();
    }
}
