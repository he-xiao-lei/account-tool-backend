package cloud.hexiaolei.accounttoolbackend.mapper;

import cloud.hexiaolei.accounttoolbackend.POJO.Entity.AccountRecordEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountRecordMapper extends BaseMapper<AccountRecordEntity> {
    //自动提供crud
}
