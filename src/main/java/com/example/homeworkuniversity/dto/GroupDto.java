package com.example.homeworkuniversity.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class GroupDto {

    @Schema(name = "id", example = "1", required = true)
    private Long id;
    @Schema(name = "number", example = "41", required = true)
    private Integer number;
    @Schema(name = "quantity", example = "4")
    private Integer quantity;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GroupDto{");
        sb.append("id=").append(id);
        sb.append(", number=").append(number);
        sb.append(", quantity=").append(quantity);
        sb.append('}');
        return sb.toString();
    }
}
