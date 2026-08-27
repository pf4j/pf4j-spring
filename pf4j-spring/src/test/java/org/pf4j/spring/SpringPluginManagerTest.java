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

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Checks the whole wiring: the plugin manager registers the classpath extensions as Spring
 * beans, and those beans can be consumed with a plain {@code @Autowired} injection point.
 */
class SpringPluginManagerTest {

    @Test
    void classpathExtensionsAreExposedAsBeans() {
        try (AnnotationConfigApplicationContext applicationContext =
                 new AnnotationConfigApplicationContext(PluginConfiguration.class)) {

            Greetings greetings = applicationContext.getBean(Greetings.class);

            assertEquals(1, greetings.greetings.size());
            assertEquals("Hello, whazzup", greetings.greetings.get(0).getGreeting());
        }
    }

    @Test
    void anExtensionIsRegisteredUnderItsClassName() {
        try (AnnotationConfigApplicationContext applicationContext =
                 new AnnotationConfigApplicationContext(PluginConfiguration.class)) {

            assertSame(
                applicationContext.getBean(WhazzupGreeting.class),
                applicationContext.getBean(WhazzupGreeting.class.getName()));
        }
    }

    @Configuration
    @Import(TestConfiguration.class)
    static class PluginConfiguration {

        @Bean
        public SpringPluginManager pluginManager() {
            return new SpringPluginManager();
        }

        @Bean
        @DependsOn("pluginManager")
        public Greetings greetings() {
            return new Greetings();
        }

    }

    static class Greetings {

        @Autowired
        private List<Greeting> greetings;

    }

}
