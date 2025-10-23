package com.example.other;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

/**
 * @author Filip Hrisafov
 */
@Configuration(proxyBeanMethods = false)
@ComponentScan(basePackageClasses = OtherRestController.class)
@EnableWebMvc
public class OtherRestConfiguration {

}
