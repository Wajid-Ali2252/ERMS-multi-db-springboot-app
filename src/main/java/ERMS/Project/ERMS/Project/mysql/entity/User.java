package ERMS.Project.ERMS.Project.mysql.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usersId")
    private Integer usersId;

    @Column(name = "teams_teamID")
    private Integer teamId;

    @Column(name = "role_id", nullable = false)
    private Integer roleId;

    @Column(name = "usersFirstName", length = 50, nullable = false)
    private String firstName;

    @Column(name = "usersMiddleName", length = 50)
    private String middleName;

    @Column(name = "usersLastName", length = 50, nullable = false)
    private String lastName;

    @Column(name = "usersLoginId", length = 50, nullable = false, unique = true)
    private String loginId;

    @Column(name = "usersPassword", length = 256, nullable = false)
    private String password;

    @Column(name = "usersCNICNumber", length = 15, nullable = false)
    private String cnicNumber;

    @Column(name = "usersEmail", length = 100)
    private String email;

    @Column(name = "userCell")
    private Integer userCell;

    @Column(name = "usersPhone", length = 25)
    private String phone;

    @Column(name = "usersAddress", length = 100)
    private String address;

    @Column(name = "creationDate")
    private Timestamp creationDate;

    @Column(name = "modifiedDate")
    private Timestamp modifiedDate;

    @Column(name = "lastLogin", nullable = false)
    private Timestamp lastLogin;

    @Column(name = "bank_code", length = 50, nullable = false)
    private String bankCode;


    @Column(name = "bank_charges", precision = 5, scale = 2)
    private BigDecimal bankCharges;

    @Column(name = "city_id")
    private Integer cityId;

    @Column(name = "userStatus")
    private Integer userStatus;

    @Column(name = "remember_token", length = 255)
    private String rememberToken;

    @Column(name = "allow_external_access")
    private Boolean allowExternalAccess;

    @Column(name = "personalEmail", length = 255)
    private String personalEmail;

    @Column(name = "personalCell")
    private Integer personalCell;

    @Column(name = "employeeNumber", length = 20)
    private String employeeNumber;

    @Column(name = "parent_usersId")
    private Integer parentUsersId;

    // Getters and Setters

    public Integer getUsersId() {
        return usersId;
    }

    public void setUsersId(Integer usersId) {
        this.usersId = usersId;
    }

    public Integer getTeamId() {
        return teamId;
    }

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCnicNumber() {
        return cnicNumber;
    }

    public void setCnicNumber(String cnicNumber) {
        this.cnicNumber = cnicNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getUserCell() {
        return userCell;
    }

    public void setUserCell(Integer userCell) {
        this.userCell = userCell;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Timestamp getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Timestamp creationDate) {
        this.creationDate = creationDate;
    }

    public Timestamp getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Timestamp modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public BigDecimal getBankCharges() {
        return bankCharges;
    }

    public void setBankCharges(BigDecimal bankCharges) {
        this.bankCharges = bankCharges;
    }

    public Integer getCityId() {
        return cityId;
    }

    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }

    public Integer getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(Integer userStatus) {
        this.userStatus = userStatus;
    }

    public String getRememberToken() {
        return rememberToken;
    }

    public void setRememberToken(String rememberToken) {
        this.rememberToken = rememberToken;
    }

    public Boolean getAllowExternalAccess() {
        return allowExternalAccess;
    }

    public void setAllowExternalAccess(Boolean allowExternalAccess) {
        this.allowExternalAccess = allowExternalAccess;
    }

    public String getPersonalEmail() {
        return personalEmail;
    }

    public void setPersonalEmail(String personalEmail) {
        this.personalEmail = personalEmail;
    }

    public Integer getPersonalCell() {
        return personalCell;
    }

    public void setPersonalCell(Integer personalCell) {
        this.personalCell = personalCell;
    }

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public Integer getParentUsersId() {
        return parentUsersId;
    }

    public void setParentUsersId(Integer parentUsersId) {
        this.parentUsersId = parentUsersId;
    }
}
