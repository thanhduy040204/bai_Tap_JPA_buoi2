package comcybersoft.demojpa10.entity;

import jakarta.persistence.*;

// dùng tên entity làm tên bảng luôn ko cân dùng @Table
@Entity(name = "users") //Thông qua Entity để cho ORM biết đây là class đại diện cho bảng trong database
//@Table(name = "users") //Đại diện cho bảng users trong database
public class Users {

    @Id //Chỉ định thuộc tính làm khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY) // tự động tăng
    private int id;
    private String email;
    private String password;

    // Bảng nào giữ khóa ngoại ( tức là bảng đọc thành chữ n) thì sẽ sử dụng
    //@ManyToOne và @JoinColumn

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Roles role;

    public Roles getRole() {
        return role;
    }

    public void setRole(Roles role) {
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
