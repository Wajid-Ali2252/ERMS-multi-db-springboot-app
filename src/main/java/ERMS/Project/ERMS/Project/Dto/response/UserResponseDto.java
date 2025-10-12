package ERMS.Project.ERMS.Project.Dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.sql.Timestamp;


@JsonPropertyOrder({
        "usersId",
        "firstName",
        "middleName",
        "lastName",
        "loginId",
        "email",
        "personalEmail",
        "cnicNumber",
        "userCell",
        "personalCell",
        "phone",
        "employeeNumber",
        "address",
        "cityName",
        "roleName",
        "allowExternalAccess",
        "userStatus",
        "lastLogin"
})
public interface UserResponseDto {


    String getFirstName();
    String getMiddleName();
    String getLastName();
    String getLoginId();
    String getEmployeeNumber();
    String getCnicNumber();


    String getEmail();
    String getPersonalEmail();
    String getPhone();
    String getPersonalCell();
    String getUserCell();
    String getAddress();
    String getCityName();


    Boolean getAllowExternalAccess();
    String getRoleName();
    Integer getUserStatus();


    Integer getUsersId();
    Timestamp getLastLogin();
}
