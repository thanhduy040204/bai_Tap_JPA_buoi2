package comcybersoft.demojpa10.controller;

import comcybersoft.demojpa10.entity.UserBaiTap;
import comcybersoft.demojpa10.repository.UserBaiTapRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usersbaitap")
public class UserBaiTapController {
    @Autowired
    private UserBaiTapRepository userBaiTapRepository;

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserBaiTap user) {
        UserBaiTap savedUser = userBaiTapRepository.save(user);
        return ResponseEntity.ok(savedUser);
    }
}
