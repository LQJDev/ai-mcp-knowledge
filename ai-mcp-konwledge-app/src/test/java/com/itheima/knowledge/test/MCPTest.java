package com.itheima.knowledge.test;

import com.itheima.knowledge.Application;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @Author 李岐鉴
 * @Date 2025/9/4
 * @Description MCPTest 类
 */
@SpringBootTest(classes = Application.class)
@RunWith(SpringRunner.class)
@Slf4j
public class MCPTest {
    @Resource
    private ChatClient.Builder chatClientBuilder;

    @Resource
    private ChatClient chatClient;

    @Test
    public void test_tool() {
        String userInput = "有哪些工具可以使用";
        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());
    }

    @Test
    public void test() {
        String userInput = "获取电脑配置";
        userInput = "获取电脑配置 在 D:\\mcp 文件夹下，创建 电脑.txt 把电脑配置写入 电脑.txt";
        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());
    }

    @Test
    public void testSaveArticle() {
        String userInput = """
            写一篇文章：
            - 场景：互联网大厂 Java 面试
            - 角色：面试官（严肃）、候选人谢飞机（水货，简单题能答对，复杂题答糊涂）
            - 每轮 1 个问题，共 1 轮，简单问题提问
            - 最后附简要答案，便于学习
            - 输出：文章标题、文章内容、文章标签（英文逗号隔开）、文章简述（40字）
            将以上内容发布文章到CSDN
            """;

        System.out.println(chatClient.prompt(userInput).call().content());
    }

}
