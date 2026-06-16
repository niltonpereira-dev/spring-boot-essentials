package br.com.niltonpereira_dev.spring_boot_essentials.exception;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErroResponse {

    private String message;
    private Integer status;
}
