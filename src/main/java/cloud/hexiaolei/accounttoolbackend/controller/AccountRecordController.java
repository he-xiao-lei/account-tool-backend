package cloud.hexiaolei.accounttoolbackend.controller;

import cloud.hexiaolei.accounttoolbackend.POJO.Entity.AccountRecordEntity;
import cloud.hexiaolei.accounttoolbackend.Result;
import cloud.hexiaolei.accounttoolbackend.srevice.AccountRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/admin")
public class AccountRecordController {
    public final AccountRecordService accountRecordService;
    
    public AccountRecordController(AccountRecordService accountRecordService) {
        this.accountRecordService = accountRecordService;
    }
    
    @GetMapping("/showAllRecord")
    public Result<List<AccountRecordEntity>> showAllRecord() {
        log.info("调用了方法");
        List<AccountRecordEntity> list = accountRecordService.list();
        
        return Result.success(list);
    }
}
