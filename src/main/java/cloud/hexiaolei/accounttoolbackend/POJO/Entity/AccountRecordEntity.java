package cloud.hexiaolei.accounttoolbackend.POJO.Entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("account_record")
public class AccountRecordEntity { // 暂时使用这个作为全部流转工具
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    public Long id;
    //1 收入 2 支出
    public String typeName;
    // 钱数
    public String amount;
    
    public LocalDateTime createTime;
    public LocalDateTime updateTime;
    
    
}
