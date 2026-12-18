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

import java.nio.charset.StandardCharsets;
import java.security.Principal;

import org.apache.catalina.realm.RealmBase;
import org.junit.jupiter.api.Test;
import org.springframework.util.DigestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class TomcatDigestAuthenticationTests {

    private final RealmBase realm = new RealmBase() {
        @Override
        protected String getPassword(String username) {
            return "known-user".equals(username) ? "null" : null;
        }

        @Override
        protected Principal getPrincipal(String username) {
            return () -> username;
        }
    };

    @Test
    void digestAuthenticationRejectsUnknownUserWithLiteralNullPassword() {
        assertNull(authenticateWithLiteralNullPassword("unknown-user"));
    }

    @Test
    void digestAuthenticationAcceptsKnownUserWithLiteralNullPassword() {
        Principal principal = authenticateWithLiteralNullPassword("known-user");

        assertNotNull(principal);
        assertEquals("known-user", principal.getName());
    }

    private Principal authenticateWithLiteralNullPassword(String username) {
        String digestA1 = md5(username + ":test-realm:null");
        String digestA2 = md5("GET:/");
        String response = md5(digestA1 + ":nonce:00000001:client-nonce:auth:" + digestA2);

        return realm.authenticate(username, response, "nonce", "00000001", "client-nonce",
                "auth", "test-realm", digestA2);
    }

    private String md5(String value) {
        return DigestUtils.md5DigestAsHex(value.getBytes(StandardCharsets.ISO_8859_1));
    }
}
