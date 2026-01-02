package cloud.hexiaolei.accounttoolbackend.srevice.impl;

import cloud.hexiaolei.accounttoolbackend.POJO.Entity.AccountRecordEntity;
import cloud.hexiaolei.accounttoolbackend.mapper.AccountRecordMapper;
import cloud.hexiaolei.accounttoolbackend.srevice.AccountRecordService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AccountRecordServiceImpl extends ServiceImpl<AccountRecordMapper, AccountRecordEntity> implements AccountRecordService {

}
