package ERMS.Project.ERMS.Project.Dto;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.validator.constraints.Length;

import java.sql.Timestamp;


public class UserRequestDto {


    private Integer usersId;

    private Integer teamId;

    @NotBlank(message =  "Role must be required")
    private Integer roleId;

    @NotBlank(message = "First name must be required")
    @Length(max = 10, message = "First name is too long")
    private String firstName;

    private String middleName;

    @NotBlank(message = "Last name must be required")
    @Length(max = 10, message = "Last name is too long")
    private String lastName;

    @NotBlank(message = "Username must be required")
    @Length(max = 20, message = "Username is too long")
    private String loginId;

    @NotBlank(message = "Password must be required")
    @Length(max = 20, message = "Username is too long")
    private String password;

    @NotBlank(message = "CNIC must be required")
    @Length(max = 15, message = "CNIC length should be 15 digits")
    private String cnicNumber;

    @NotBlank(message = "Email must be required")
    @Email(message = "Email Invalid Format Kindly use Valid Format like abc@gmail.com")
    private String email;

    @NotBlank(message = "userCell must be required")
    @Length(max = 11, message = "userCell cell length should be 11 digit")
    private Integer userCell;

    private String phone;
    @NotBlank(message = "Address must be required")
    private String address;

    private Timestamp creationDate;

    private Timestamp modifiedDate;


    private Timestamp lastLogin;

    private String bankCode;


    private Double bankCharges;

    @NotBlank(message = "City must be required")
    private Integer cityId;

    private Integer userStatus;


    private String rememberToken;


    private Boolean allowExternalAccess;


    private String personalEmail;


    private Integer personalCell;

    @NotBlank(message = "City must be required")
    private String employeeNumber;

    private Integer parentUsersId;



    //  setters


    public void setAddress(String address) {
        this.address = address;
    }



    public void setAllowExternalAccess(Boolean allowExternalAccess) {
        this.allowExternalAccess = allowExternalAccess;
    }



    public void setBankCharges(Double bankCharges) {
        this.bankCharges = bankCharges;
    }



    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }


    public void setCityId(Integer cityId) {
        this.cityId = cityId;
    }



    public void setCnicNumber(String cnicNumber) {
        this.cnicNumber = cnicNumber;
    }



    public void setCreationDate(Timestamp creationDate) {
        this.creationDate = creationDate;
    }



    public void setEmail(String email) {
        this.email = email;
    }



    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }



    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }



    public void setLastLogin(Timestamp lastLogin) {
        this.lastLogin = lastLogin;
    }



    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }



    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }



    public void setModifiedDate(Timestamp modifiedDate) {
        this.modifiedDate = modifiedDate;
    }



    public void setParentUsersId(Integer parentUsersId) {
        this.parentUsersId = parentUsersId;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public void setPersonalCell(Integer personalCell) {
        this.personalCell = personalCell;
    }



    public void setPersonalEmail(String personalEmail) {
        this.personalEmail = personalEmail;
    }



    public void setPhone(String phone) {
        this.phone = phone;
    }



    public void setRememberToken(String rememberToken) {
        this.rememberToken = rememberToken;
    }


    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }


    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }


    public void setUserCell(Integer userCell) {
        this.userCell = userCell;
    }



    public void setUsersId(Integer usersId) {
        this.usersId = usersId;
    }


    public void setUserStatus(Integer userStatus) {
        this.userStatus = userStatus;
    }
}
