
package ERMS.Project.ERMS.Project.Dto.response;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;


public class ApiResponse<T> {
    private boolean success;
    private String message;
    private List<T> data;
    private List<String> error;
    private LocalDateTime timestamp;

    public ApiResponse(boolean success,String message,List<T> data,List<String> error,LocalDateTime timestamp)
    {
        this.success = success;
        this.message=message;
        this.data=data;
        this.error = error;
        this.timestamp=timestamp;
    }

    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
        this.data = Collections.emptyList();
        this.error = Collections.emptyList();
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(String message, List<T> data) {
        this.success = true;
        this.message = message;
        this.data = data;
        this.error = Collections.emptyList();
        this.timestamp = LocalDateTime.now();
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public List<String> getError() {
        return error;
    }

    public void setError(List<String> error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public static <T> ApiResponse<T> success(String message, List<T> data) {
        return new ApiResponse<>(true, message, data, Collections.emptyList(), LocalDateTime.now());
    }

    public static <T> ApiResponse<T> error(String message, List<String> errors) {
        return new ApiResponse<>(false, message, Collections.emptyList(), errors, LocalDateTime.now());
    }
}
