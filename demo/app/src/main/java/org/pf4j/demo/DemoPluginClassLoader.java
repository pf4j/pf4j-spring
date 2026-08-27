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
package org.pf4j.demo;

import org.pf4j.PluginClassLoader;
import org.pf4j.PluginDescriptor;
import org.pf4j.PluginManager;

/**
 * Excludes the {@code org.pf4j.demo} package from parent delegation.
 * <p>
 * PF4J delegates every {@code org.pf4j.*} class to the parent class loader. As the demo plugins
 * live in {@code org.pf4j.demo}, they would never be found in their own plugin archive. A regular
 * application does not need this class: its plugins are not in the {@code org.pf4j} package.
 *
 * @author Decebal Suiu
 */
class DemoPluginClassLoader extends PluginClassLoader {

    public DemoPluginClassLoader(PluginManager pluginManager, PluginDescriptor pluginDescriptor, ClassLoader parent) {
        super(pluginManager, pluginDescriptor, parent);
    }

    @Override
    protected boolean shouldDelegateToParent(String className) {
        return super.shouldDelegateToParent(className) && !className.startsWith("org.pf4j.demo");
    }

}
