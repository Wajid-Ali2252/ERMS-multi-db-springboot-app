package ERMS.Project.ERMS.Project.mysql.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "options")
public class Options {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    @Column(name = "optionTitle")
    private String optionTitle;
}
