package comcybersoft.demojpa10.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class insertRoleRequest {
   // @JsonProperty
    private String roleName;

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
