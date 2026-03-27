package com.hrup.ai.guardrail;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Slf4j
public class SafeInputGuardrail implements InputGuardrail {

    // 简单的敏感词列表
    private static final List<String> SENSITIVE_WORDS = Arrays.asList(
            "暴力",
            "色情",
            "赌博",
            "毒品",
            "加微信"
    );

    @Override
    public InputGuardrailResult validate(UserMessage userMessage){
        String text = userMessage.singleText();

        if (text == null || text.isEmpty()) {
            return InputGuardrailResult.success();
        }

        for (String sensitiveWord : SENSITIVE_WORDS) {
            if (text.contains(sensitiveWord)) {
                log.warn("检测到敏感词：{}", sensitiveWord);
                return fatal("包含敏感词:" + sensitiveWord);
            }
        }

        return InputGuardrailResult.success();
    }

}
