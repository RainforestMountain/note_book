package com.hongshu.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 网关启动程序
 *
 * @author hongshu
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class HongShuGatewayApplication {
    public static void main(String[] args) {
        SpringApplication.run(HongShuGatewayApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  网关启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }
}
