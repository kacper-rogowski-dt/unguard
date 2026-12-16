/*
 * Copyright 2023 Dynatrace LLC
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

package org.dynatrace.profileservice;

import org.apache.catalina.util.ServerInfo;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ProfileServiceApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void tomcatVersionIncludesDigestAuthenticationFix() {
        String[] version = ServerInfo.getServerNumber().split("\\.");
        assertThat(version[0]).isEqualTo("9");
        assertThat(version[1]).isEqualTo("0");
        assertThat(Integer.parseInt(version[2])).isGreaterThanOrEqualTo(118);
    }

}
