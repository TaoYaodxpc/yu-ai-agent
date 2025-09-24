package com.yupi.yuaiagent.demo.invoke;

import cn.hutool.http.HttpRequest;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;

/**
 *
 * @author whu
 * @date 2025/9/23
 * @Version v1.0
 */

public class HttpAiInvoke {
    public static void main(String[] args) {
        String apiKey = TestApiKey.API_KEY; // 或直接写死： "sk-xxxxx"
        String url = "https://dashscope.aliyuncs.com/api/v1/services/aigc/text-generation/generation";

        // 构造请求体
        JSONObject body = new JSONObject();
        body.set("model", "qwen-plus");

        JSONArray messages = new JSONArray()
                .put(JSONUtil.createObj()
                        .set("role", "system")
                        .set("content", "You are a helpful assistant."))
                .put(JSONUtil.createObj()
                        .set("role", "user")
                        .set("content", "你是谁？"));

        JSONObject input = new JSONObject();
        input.set("messages", messages);
        body.set("input", input);

        body.set("parameters", JSONUtil.createObj()
                .set("result_format", "message"));

        // 发送请求
        String resp = HttpRequest.post(url)
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .body(body.toString())
                .execute()
                .body();

        System.out.println(resp);
    }
}
