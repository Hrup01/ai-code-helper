package com.hrup.ai;


import com.hrup.ai.guardrail.SafeInputGuardrail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import reactor.core.publisher.Flux;

import java.util.List;


@InputGuardrails({SafeInputGuardrail.class})
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "System-prompt.txt")
    String Chat(String userMessage);

    @SystemMessage(fromResource = "System-prompt.txt")
    Report ChatForReport(String userMessage);
    //学习报告
    record Report(String username, List<String> suggestLists){}


    //返回
    @SystemMessage(fromResource = "System-prompt.txt")
    Result<String> getFormatResult(String userMessage);


    //流式返回
    @SystemMessage(fromResource = "System-prompt.txt")
    Flux<String> ChatStream(@MemoryId int memoryId , @UserMessage String userMessage);
}
