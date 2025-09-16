package comcybersoft.demojpa10.service;

import comcybersoft.demojpa10.entity.Roles;
import comcybersoft.demojpa10.repository.RoleRepository;
import comcybersoft.demojpa10.request.insertRoleRequest;
import comcybersoft.demojpa10.request.updateRoleRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;
    public boolean insertRole(insertRoleRequest roleRequest){
        Roles roles = new Roles();
        roles.setName(roleRequest.getRoleName());
        roles.setCreatedTime(LocalDateTime.now());
        Roles roleInserted = roleRepository.save(roles);
        return true;
    }


    /**
     * SELECT * //find
     * FROM roles r
     * WHERE r.id = '' By =>findById
     */
    public boolean updateRole(updateRoleRequest roleRequest){
        Optional<Roles> roles = roleRepository.findById(roleRequest.getId());
        if(roles.isPresent()){
            Roles rolesEntity = roles.get();
            rolesEntity.setName(roleRequest.getRoleName());
            roleRepository.save(rolesEntity);
        }


////        Roles roles = new Roles();
////        roles.setId(roleRequest.getId());
////        roles.setName(roleRequest.getRoleName());
//
//        roleRepository.save(roles);
        return true;
    }
}
