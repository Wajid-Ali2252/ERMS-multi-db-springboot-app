package ERMS.Project.ERMS.Project.oracle.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "employees")  
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  
    private Long id;

    @Column(nullable = false)
    private String name;

    private String department;

    private Double salary;
}
