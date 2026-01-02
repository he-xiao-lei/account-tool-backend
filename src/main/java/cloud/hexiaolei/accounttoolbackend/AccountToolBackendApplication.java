package cloud.hexiaolei.accounttoolbackend;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@Slf4j
@SpringBootApplication
@MapperScan("cloud.hexiaolei.accounttoolbackend.mapper")
public class AccountToolBackendApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(AccountToolBackendApplication.class, args);
    }
    
}
