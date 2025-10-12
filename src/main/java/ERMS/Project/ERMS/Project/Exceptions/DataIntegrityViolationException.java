package ERMS.Project.ERMS.Project.Exceptions;

import javax.xml.crypto.Data;

public class DataIntegrityViolationException extends  RuntimeException{

    public DataIntegrityViolationException(String message)
    {
        super(message);
    }
}
