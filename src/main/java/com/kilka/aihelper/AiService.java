package com.kilka.aihelper;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AiService {
    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Scheduled(fixedRate = 300000)
    public void aiCall(){
        String topic = "Сгенерируй простой короткий совет по разработка SPRING WEB приложений";
        System.out.println(openAiChatModel.call(topic));
    }
}
