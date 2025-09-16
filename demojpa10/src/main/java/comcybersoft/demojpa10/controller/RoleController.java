package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.Roles;
import comcybersoft.demojpa10.request.insertRoleRequest;
import comcybersoft.demojpa10.request.updateRoleRequest;
import comcybersoft.demojpa10.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
public class RoleController {
//DTO: data transfer object:  mình muốn trả cái gì cho FE thì sài DTO

    @Autowired
    private RoleService roleService;
    @PostMapping
    public ResponseEntity<?> insertRole(@RequestBody insertRoleRequest roleRequest) {
        roleService.insertRole(roleRequest);
        return ResponseEntity.ok("Insert");
    }

    @PutMapping
    public ResponseEntity<?> updateRoles(@RequestBody updateRoleRequest roleRequest) {
        roleService.updateRole(roleRequest);
        return ResponseEntity.ok("Update");
    }
}
