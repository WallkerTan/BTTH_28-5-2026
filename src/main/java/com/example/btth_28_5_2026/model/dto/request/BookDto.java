package com.example.btth_28_5_2026.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class BookDto {
    @NotBlank(message = "ten sach khong duoc de trong")
    private String title;
    @NotBlank(message = "ten khong duoc bo trong")
    private String author;
    @NotBlank(message = "the loai khong duoc bo trong")
    private String category;
    @PositiveOrZero(message = "so luong >= 0")
    private Integer quantity;
}
