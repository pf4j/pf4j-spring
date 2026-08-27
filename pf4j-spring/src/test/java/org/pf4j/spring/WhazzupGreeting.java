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

import org.pf4j.Extension;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * A classpath (non plugin) extension. The PF4J annotation processor indexes it in
 * {@code META-INF/extensions.idx} so that {@link ExtensionsInjector} picks it up.
 */
@Extension
public class WhazzupGreeting implements Greeting {

    @Autowired
    private MessageProvider messageProvider;

    @Override
    public String getGreeting() {
        return messageProvider.getMessage() + ", whazzup";
    }

}
