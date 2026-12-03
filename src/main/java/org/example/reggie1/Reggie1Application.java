package org.example.reggie1;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan //扫描@WebFilter过滤器注解，非常关键！
public class Reggie1Application {
    public static void main(String[] args) {
        SpringApplication.run(Reggie1Application.class,args);
    }
}
