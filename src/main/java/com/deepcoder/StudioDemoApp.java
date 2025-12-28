package com.deepcoder;

import org.bsc.langgraph4j.GraphStateException;
import org.bsc.langgraph4j.StateGraph;
import org.bsc.langgraph4j.state.AgentState;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import static org.bsc.langgraph4j.StateGraph.END;
import static org.bsc.langgraph4j.StateGraph.START;

@SpringBootApplication

public class StudioDemoApp {

    public static void main(String[] args) {
        SpringApplication.run(StudioDemoApp.class, args);
    }

    /**
     * 定义并暴露一个智能体图，Studio 会自动发现标注为 Bean 的 CompiledGraph
     */
    @Bean
    public StateGraph<AgentState> myAgentGraph() throws GraphStateException {
        return new StateGraph<>(AgentState::new)
            // 节点 1: 模拟思考过程
            .addNode("thinking_node", state -> CompletableFuture.completedFuture(
                Map.of("status", "thought_completed")
            ))
            // 节点 2: 模拟生成回复
            .addNode("response_node", state -> {
                String input = (String) state.data().get("input");
                return CompletableFuture.completedFuture(
                        Map.of("output", "Studio 收到指令: " + input)
                );
            })
            // 定义流转路径 [10, 11]
            .addEdge(START, "thinking_node")
            .addEdge("thinking_node", "response_node")
            .addEdge("response_node", END);
    }
}