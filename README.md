# dynamic-code-example
动态加载编码示例

```sql
INSERT INTO example.dy_code_config (ID, APP_ID, CONFIG_TYPE, CONFIG_KEY, CODE_NAME, CONFIG_VAL, CONFIG_VAL_EXT, CONFIG_VAL_EXT1, CONFIG_VAL_EXT2, CONFIG_VAL_EXT3, ENABLED, REMARK, CREATED_BY, CREATED_TIME, LAST_UPDATED_BY, LAST_UPDATED_TIME, DELETED) VALUES (1, 'APP-ID', 0, 'CustomBExe', 'CustomBExe', 'import com.alibaba.fastjson2.JSONObject;
import com.coke.base.AbstractExe;
import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author wuq
 * @version 1.0.0
 * @class CustomBExe.java
 * @department R&D Center
 * @date 2025/11/20 10:09
 * @desc
 */
public class CustomBExe extends AbstractExe {
    private static final Logger log = LoggerFactory.getLogger(CustomBExe.class);
    @Override
    public ApiResponse execute(ApiRequest apiRequest) throws Throwable {
        log.info("CustomBExe.execute|{}", JSONObject.toJSONString(apiRequest));
        return new ApiResponse().setId(apiRequest.getId() + 12L).setName("wuqB").setInput(apiRequest.getInput()).setOutput("wuqB");
    }
}', '', '', '', '', 1, '', '1', '2025-11-20 10:11:56', '1', '2025-11-20 10:11:59', 0);
INSERT INTO example.dy_code_config (ID, APP_ID, CONFIG_TYPE, CONFIG_KEY, CODE_NAME, CONFIG_VAL, CONFIG_VAL_EXT, CONFIG_VAL_EXT1, CONFIG_VAL_EXT2, CONFIG_VAL_EXT3, ENABLED, REMARK, CREATED_BY, CREATED_TIME, LAST_UPDATED_BY, LAST_UPDATED_TIME, DELETED) VALUES (2, 'APP-ID', 0, 'CustomCExe', 'CustomCExe', 'import com.alibaba.fastjson2.JSONObject;
import com.coke.base.AbstractExe;
import com.coke.base.request.ApiRequest;
import com.coke.base.response.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author wuq
 * @version 1.0.0
 * @class CustomBExe.java
 * @department R&D Center
 * @date 2025/11/20 10:09
 * @desc
 */
public class CustomCExe extends AbstractExe {
    private static final Logger log = LoggerFactory.getLogger(CustomCExe.class);
    @Override
    public ApiResponse execute(ApiRequest apiRequest) throws Throwable {
        log.info("CustomCExe.execute|{}", JSONObject.toJSONString(apiRequest));
        return new ApiResponse().setId(apiRequest.getId() + 20L).setName("wuqC").setInput(apiRequest.getInput()).setOutput("wuqC");
    }
}
', '', '', '', '', 1, '', '1', '2025-11-20 10:18:28', '1', '2025-11-20 10:18:32', 0);

```