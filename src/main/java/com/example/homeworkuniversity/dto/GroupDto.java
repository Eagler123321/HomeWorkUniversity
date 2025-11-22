package com.example.homeworkuniversity.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class GroupDto {
    @Schema(name = "id", example = "1", required = true)
    private Long id;
    @Schema(name = "number", example = "41", required = true)
    private Integer number;
    @Schema(name = "quantity", example = "4")
    private Integer quantity;

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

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
