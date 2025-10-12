package ERMS.Project.ERMS.Project.mysql.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer Id;

    @NotBlank(message = "Role name cannot be blank")
    @Column(name = "roleName")
    private  String RoleName ;

    @Column(name = "creationDate")
    LocalDateTime CreationDate;


//    getters and setters

    public int getId()
    {
        return Id;
    }
    public void setId(Integer id)
    {
        this.Id = Id;
    }

    public String getRoleName()
    {
        return this.RoleName;
    }
    public  void setRoleName(String RoleName){
         this.RoleName =RoleName;
    }

    @OneToMany(mappedBy = "role")
    List<User> users;


}
