package io.github.jhipster.sample.config;

import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.testcontainers.containers.output.Slf4jLogConsumer;
import org.testcontainers.couchbase.BucketDefinition;
import org.testcontainers.couchbase.CouchbaseContainer;

@TestConfiguration(proxyBeanMethods = false)
public class CouchbaseTestContainer {

    public static final String BUCKET_NAME = "testBucket";

    private static final CouchbaseContainer COUCHBASE_CONTAINER = (CouchbaseContainer) new CouchbaseContainer("couchbase/server:8.0.4")
        .withBucket(new BucketDefinition(BUCKET_NAME))
        .withLogConsumer(new Slf4jLogConsumer(LoggerFactory.getLogger(CouchbaseTestContainer.class)));

    @Bean
    @ServiceConnection
    CouchbaseContainer couchbaseContainer() {
        return COUCHBASE_CONTAINER;
    }

    @Bean
    DynamicPropertyRegistrar couchbaseProperties(CouchbaseContainer couchbaseContainer) {
        return registry -> {
            registry.add("jhipster.database.couchbase.bucket-name", () -> BUCKET_NAME);
            registry.add("jhipster.database.couchbase.scope-name", () -> "testScope");
        };
    }
}
