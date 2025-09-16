package ERMS.Project.ERMS.Project.Dto;

import java.sql.Timestamp;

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
    Integer getPersonalCell();
    Integer getUserCell();
    String getAddress();
    Integer getCityId();


    Boolean getAllowExternalAccess();
    Integer getRoleId();
    Integer getUserStatus();


    Integer getUsersId();
    Timestamp getLastLogin();
}
