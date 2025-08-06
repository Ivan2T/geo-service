package com.social.network.geo_service.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import software.amazon.awssdk.services.s3.S3Client;

import static org.junit.jupiter.api.Assertions.*;

class S3ConfigTest {

    private S3Config config;

    @BeforeEach
    void setUp() {
        config = new S3Config();
        ReflectionTestUtils.setField(config, "accessKey", "test-access-key");
        ReflectionTestUtils.setField(config, "secretKey", "test-secret-key");
        ReflectionTestUtils.setField(config, "region", "us-east-1");
        ReflectionTestUtils.setField(config, "endpoint", "http://localhost:4566");
    }

    @Test
    void s3Client_ShouldNotBeNull() {
        S3Client client = config.s3Client();
        assertNotNull(client);
    }
}
