package comcybersoft.demojpa10.repository;

import comcybersoft.demojpa10.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Component, @Service, @Repository: Đưa nguyên class lên IOC

@Repository
//tham số 1: Tên của entity đại diện cho bảng JPA viết truy vấn
//tham số 2: Kiểu dữ liệu của khóa chính trong entity
public interface RoleRepository extends JpaRepository<Roles, Integer> {
}
