/*
 * Copyright (C) 2012-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.pf4j.spring;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pf4j.ExtensionPoint;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

class SingletonSpringExtensionFactoryTest {

    private AnnotationConfigApplicationContext applicationContext;
    private SpringPluginManager pluginManager;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(TestConfiguration.class);
        pluginManager = new SpringPluginManager();
        pluginManager.setApplicationContext(applicationContext);
    }

    @AfterEach
    void tearDown() {
        applicationContext.close();
    }

    @Test
    void everyExtensionIsASingletonWhenNoClassIsSpecified() {
        SingletonSpringExtensionFactory factory = new SingletonSpringExtensionFactory(pluginManager);

        assertSame(factory.create(FirstExtension.class), factory.create(FirstExtension.class));
        assertSame(factory.create(SecondExtension.class), factory.create(SecondExtension.class));
    }

    @Test
    void onlyTheSpecifiedExtensionsAreSingletons() {
        SingletonSpringExtensionFactory factory =
            new SingletonSpringExtensionFactory(pluginManager, FirstExtension.class.getName());

        assertSame(factory.create(FirstExtension.class), factory.create(FirstExtension.class));
        assertNotSame(factory.create(SecondExtension.class), factory.create(SecondExtension.class));
    }

    public static class FirstExtension implements ExtensionPoint {
    }

    public static class SecondExtension implements ExtensionPoint {
    }

}
