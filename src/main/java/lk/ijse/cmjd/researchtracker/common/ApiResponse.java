package lk.ijse.cmjd.researchtracker.common;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private String message;
    private T data;

    public static <T> ApiResponse<T> of(String msg, T data) {
        return new ApiResponse<>(msg, data);
    }
}
