package org.acme;

import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.util.JsonSerialization;

public class UserExport {
    public String toJson(UserRepresentation user) throws java.io.IOException {
        return JsonSerialization.writeValueAsString(user);
    }
}
