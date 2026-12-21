package dev.sorokin.eventmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record LocationRequest(

        @NotBlank(message = "Название локации не может быть пустым")
        @Size(max = 255)
        String name,

        @NotBlank(message = "Адрес локации не может быть пустым")
        @Size(max = 500)
        String address,

        @NotNull(message = "Вместимость должна быть указана")
        @Positive(message = "Вместимость должна быть положительной")
        Integer capacity,

        String description

) {
}
