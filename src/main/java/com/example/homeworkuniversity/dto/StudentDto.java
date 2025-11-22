package com.example.homeworkuniversity.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    @Schema(name = "id", example = "1", required = true)
    private Long id;
    @Schema(name = "surname", example = "Попов", required = true)
    private String surname;
    @Schema(name = "studentGroupId", example = "2", required = true)
    private Long studentGroupId;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StudentDto{");
        sb.append("id=").append(id);
        sb.append(", surname='").append(surname).append('\'');
        sb.append(", studentGroupId=").append(studentGroupId);
        sb.append('}');
        return sb.toString();
    }
}
