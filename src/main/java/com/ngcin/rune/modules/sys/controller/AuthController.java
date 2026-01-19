package com.ngcin.rune.modules.sys.controller;

import com.ngcin.rune.common.security.JwtTokenProvider;
import com.ngcin.rune.common.result.Result;
import com.ngcin.rune.common.result.ResultCode;
import com.ngcin.rune.common.security.OathUserDetails;
import com.ngcin.rune.modules.sys.dto.LoginRequest;
import com.ngcin.rune.modules.sys.dto.LoginResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private static final String CAPTCHA_PREFIX = "rune:captcha:";

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final StringRedisTemplate redisTemplate;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        String captchaKey = CAPTCHA_PREFIX + request.getCaptchaKey();
        String cachedAnswer = redisTemplate.opsForValue().get(captchaKey);

        System.out.println(passwordEncoder.encode("admin123"));

        if (cachedAnswer == null || !cachedAnswer.equals(request.getCaptchaAnswer())) {
            redisTemplate.delete(captchaKey);
            return Result.fail(ResultCode.UNAUTHORIZED, "验证码错误");
        }

        redisTemplate.delete(captchaKey);

        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            OathUserDetails userDetails = (OathUserDetails) authentication.getPrincipal();
            String token = jwtTokenProvider.generateToken(userDetails.getUsername(), userDetails.getId());

            LoginResponse response = LoginResponse.builder()
                .token(token)
                .user(LoginResponse.UserInfo.builder()
                    .id(userDetails.getId())
                    .username(userDetails.getUsername())
                    .nickname(userDetails.getNickname())
                    .avatar(userDetails.getAvatar())
                    .build())
                .build();

            return Result.success(response);

        } catch (AuthenticationException e) {
            log.warn("登录失败: {}", e.getMessage());
            return Result.fail(ResultCode.UNAUTHORIZED, "用户名或密码错误");
        }
    }


}
