package com.shop.smart_shop_qjx.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        // 管理员
        UserDetails admin = User.withUsername("admin")
                .password("{noop}123456")
                .roles("ADMIN")
                .build();

        // 游客（仅查看权限）
        UserDetails bob = User.withUsername("bob")
                .password("{noop}123456")
                .roles("GUEST")
                .build();

        return new InMemoryUserDetailsManager(admin, bob);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/product/list", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .authorizeHttpRequests(auth -> auth
                        // 静态资源和登录页公开
                        .requestMatchers("/images/**", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/login", "/login?logout").permitAll()
                        .requestMatchers("/", "/index").permitAll()

                        // 列表页需要登录（admin 和 bob 均可）
                        .requestMatchers("/product/list", "/category/list").authenticated()

                        // 所有修改操作（新增、编辑、删除）仅允许 ADMIN 角色
                        .requestMatchers("/product/add", "/product/edit/**", "/product/save", "/product/update", "/product/delete/**")
                        .hasRole("ADMIN")
                        .requestMatchers("/category/add", "/category/edit/**", "/category/save", "/category/update", "/category/delete/**")
                        .hasRole("ADMIN")

                        // 其他请求需要认证
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}