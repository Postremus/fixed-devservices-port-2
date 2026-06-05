package org.acme;

import java.util.UUID;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class MyEntityTest {

    @Inject
    EntityManager em;

    @Test
    @Transactional
    void testSomething() {
        MyEntity entity = new MyEntity();
        entity.field = UUID.randomUUID().toString();

        em.persist(entity);
    }
}
