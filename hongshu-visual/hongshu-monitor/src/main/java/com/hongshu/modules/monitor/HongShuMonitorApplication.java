package com.hongshu.modules.monitor;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 监控中心
 *
 * @author hongshu
 */
@EnableAdminServer
@SpringBootApplication
public class HongShuMonitorApplication {
    public static void main(String[] args) {
        SpringApplication.run(HongShuMonitorApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  监控中心启动成功   ლ(´ڡ`ლ)ﾞ  ");
    }
}
