package com.ngcin.rune.modules.sys.dto;

import lombok.Data;

@Data
public class CaptchaResponse {
    private String key;
    private String image;
}
