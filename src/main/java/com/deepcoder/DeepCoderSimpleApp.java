package com.deepcoder;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

import static org.bsc.langgraph4j.StateGraph.END;
import static org.bsc.langgraph4j.StateGraph.START;

@SpringBootApplication
public class DeepCoderSimpleApp {

    public static void main(String[] args) {
        System.out.println("Hello, DeepCoder!");

        // 1. 初始化 Javelit 环境 (Java 界的 Streamlit) [2, 4]
        /*Javelit.run(ui -> {
            ui.title("DeepCoder 极简助理");

            // 模拟 Spring AI 的 ChatClient (在实际 Spring Boot 环境中通过注入获取) [1]
            // ChatClient chatClient = ...

            // 2. 定义 LangGraph4j 状态与工作流 [5, 6]
            var workflow = new StateGraph<>(AgentState::new)
                // 添加逻辑节点：调用 Spring AI 处理输入 [7, 8]
                .addNode("chat_node", state -> {
                    String userInput = (String) state.data().get("input");

                    // 此处演示逻辑：实际应用中调用 Spring AI 的 chatClient.prompt(userInput).call().content()
                    String aiResponse = "DeepCoder 收到您的请求: '" + userInput + "'。这是模拟的推理结果。";

                    return Map.of("output", aiResponse);
                })
                // 定义流转路径 [9, 10]
                .addEdge(START, "chat_node")
                .addEdge("chat_node", END);

            var graph = workflow.compile();

            // 3. 构建 Javelit 前端交互界面 [2]
            String input = ui.textInput("请输入您想要咨询的编程问题:");

            if (ui.button("开始推理")) {
                ui.write("智能体思考中...");

                try {
                    // 执行图逻辑并获取最终状态 [11, 12]
                    var resultState = graph.invoke(Map.of("input", input));

                    // 输出结果到界面
                    ui.success("推理完成！");
                    ui.write("AI 回复: " + resultState.get("output"));
                } catch (Exception e) {
                    ui.error("运行出错: " + e.getMessage());
                }
            }
        });*/
    }
}