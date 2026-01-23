package com.ngcin.rune.modules.sys.service.impl;

import com.ngcin.rune.common.security.OathUserDetails;
import com.ngcin.rune.modules.sys.entity.User;
import com.ngcin.rune.modules.sys.mapper.UserMapper;
import com.ngcin.rune.modules.sys.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User q = new User();
        q.setUsername(username);
        User user = userMapper.selectOne(q);
        if (user == null || user.getStatus() == 0 || user.getDeleted() == 1) {
            throw new UsernameNotFoundException("用户不存在或已被禁用");
        }

        // 构建用户权限列表
        List<SimpleGrantedAuthority> authorities;
        if (user.getUsername().equals("admin")) {
            // 如果用户有角色，添加 ROLE_ 前缀（Spring Security 要求）
            authorities = Collections.singletonList(
                    new SimpleGrantedAuthority("ROLE_SUPER_ADMIN")
            );
        } else {
            authorities = Collections.singletonList(
                    new SimpleGrantedAuthority("ROLE_NORMAL")
            );
        }

        return OathUserDetails.builder()
            .id(user.getId())
            .username(user.getUsername())
            .password(user.getPassword())
            .nickname(user.getNickname())
            .avatar(user.getAvatar())
            .authorities(authorities)
            .accountNonExpired(true)
            .accountNonLocked(true)
            .credentialsNonExpired(true)
            .enabled(user.getStatus() == 1)
            .build();
    }
}
