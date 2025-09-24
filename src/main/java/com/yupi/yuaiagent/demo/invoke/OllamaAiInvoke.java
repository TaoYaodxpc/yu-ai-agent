package com.yupi.yuaiagent.demo.invoke;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 *
 * @author whu
 * @date 2025/9/24
 * @Version v1.0
 */
@Component
public class OllamaAiInvoke implements CommandLineRunner {

    @Resource
    private ChatModel ollamaChatModel;


    @Override
    public void run(String... args) throws Exception {
        AssistantMessage assistantMessage = ollamaChatModel.call(new Prompt("我是桃夭，来自武汉大学的学生，介绍一下你自己吧"))
                .getResult()
                .getOutput();
        System.out.println("======================OllamaAiInvoke==================");
        System.out.println(assistantMessage.getText());
    }
}
