package com.ngcin.rune.modules.sys.controller;

import com.ngcin.rune.common.result.Result;
import com.ngcin.rune.modules.sys.dto.CaptchaResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class CaptchaController {

    private static final String CAPTCHA_PREFIX = "rune:captcha:";
    private static final long CAPTCHA_EXPIRE = 5L;

    private final StringRedisTemplate redisTemplate;

    @GetMapping("/captcha")
    public Result<CaptchaResponse> getCaptcha() throws IOException {
        CaptchaInfo captchaInfo = generateCaptcha();

        String key = UUID.randomUUID().toString().replace("-", "");
        String redisKey = CAPTCHA_PREFIX + key;
        redisTemplate.opsForValue().set(redisKey, captchaInfo.answer, CAPTCHA_EXPIRE, TimeUnit.MINUTES);

        String imageBase64 = generateCaptchaImage(captchaInfo.expression);

        CaptchaResponse response = new CaptchaResponse();
        response.setKey(key);
        response.setImage(imageBase64);

        return Result.success(response);
    }

    private CaptchaInfo generateCaptcha() {
        Random random = new Random();
        int num1 = random.nextInt(10) + 1;
        int num2 = random.nextInt(10) + 1;
        int operator = random.nextInt(3);

        String expression;
        int answer;

        switch (operator) {
            case 0:
                expression = num1 + " + " + num2 + " = ?";
                answer = num1 + num2;
                break;
            case 1:
                expression = num1 + " - " + num2 + " = ?";
                answer = num1 - num2;
                break;
            default:
                expression = num1 + " × " + num2 + " = ?";
                answer = num1 * num2;
                break;
        }

        return new CaptchaInfo(expression, String.valueOf(answer));
    }

    private String generateCaptchaImage(String expression) throws IOException {
        int width = 120;
        int height = 40;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        g2d.setFont(new Font("Arial", Font.BOLD, 24));

        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(expression);
        int x = (width - textWidth) / 2;
        int y = (height + fm.getAscent()) / 2 - 2;

        g2d.setColor(new Color(59, 130, 246));
        g2d.drawString(expression, x, y);

        for (int i = 0; i < 5; i++) {
            g2d.setColor(new Color(
                new Random().nextInt(100) + 100,
                new Random().nextInt(100) + 100,
                new Random().nextInt(100) + 100
            ));
            g2d.drawLine(
                new Random().nextInt(width),
                new Random().nextInt(height),
                new Random().nextInt(width),
                new Random().nextInt(height)
            );
        }

        g2d.dispose();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "png", baos);
        byte[] imageBytes = baos.toByteArray();

        return Base64.getEncoder().encodeToString(imageBytes);
    }

    private record CaptchaInfo(String expression, String answer) {}
}
