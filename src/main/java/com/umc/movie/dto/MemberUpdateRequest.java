package com.umc.movie.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MemberUpdateRequest(
        @Schema(description = "바꿀 닉네임 (2~12자)",
                example = "영화매니아")
        @NotBlank(message = "닉네임을 입력해주세요.")
        @Size(
                min = 2,
                max = 12,
                message = "닉네임은 2~12자로 입력해주세요."
        )
        String nickname
) {
}
