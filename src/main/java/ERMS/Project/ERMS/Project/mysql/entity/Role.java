package ERMS.Project.ERMS.Project.mysql.entity;

import jakarta.persistence.*;
import org.springframework.security.core.parameters.P;

import java.time.LocalDateTime;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private  Integer id;

    @Column(name = "roleName")
    private  String roleName ;

    @Column(name = "creationDate")
    LocalDateTime creationDate;


//    getters and setters

    public int getId()
    {
        return id;
    }
    public Integer setId(Integer id)
    {
       return this.id = id;
    }

    public String getRoleName()
    {
        return this.roleName;
    }
    public  String setRoleName(String roleName){
        return this.roleName =roleName;
    }


}
