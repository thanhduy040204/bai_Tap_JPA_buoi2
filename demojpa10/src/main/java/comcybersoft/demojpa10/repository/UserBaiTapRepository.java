package comcybersoft.demojpa10.repository;

import comcybersoft.demojpa10.entity.UserBaiTap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserBaiTapRepository  extends JpaRepository<UserBaiTap, Integer> {
}
