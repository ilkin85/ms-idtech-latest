package az.ingress.msidtech.event;

import lombok.Data;

import java.io.Serializable;

@Data
public class BirthdayEvent implements Serializable {
    private Long teacherId;
    private String teacherName;
    private String teacherSurName;
    private String email;
    private String message;
}