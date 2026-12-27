/*
 * Copyright 2022 Thoughtworks, Inc.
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

package cd.go.contrib.elasticagent.utils;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class UtilTest {    @Test
    public void shouldMaskSensitiveValues() {
        for (String name : List.of("GO_EA_AUTO_REGISTER_KEY", "api_token", "CLIENT_SECRET", "DB_PASSWORD", "AWS_CREDENTIALS")) {
            assertThat(Util.maskIfSensitive(name, "value")).isEqualTo("****");
        }
        assertThat(Util.maskIfSensitive("PATH", "/bin")).isEqualTo("/bin");
        assertThat(Util.maskIfSensitive("GO_EA_SERVER_URL", "https://host:8154/go")).isEqualTo("https://host:8154/go");
        assertThat(Util.maskIfSensitive("HTTP_PROXY", "http://user:pw@host:3128")).isEqualTo("http://****@host:3128");
    }
}
