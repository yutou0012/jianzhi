package com.controller;

import com.utils.R;
import java.util.Map;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    // 把你申请到的 API Key 粘贴在这里
    private static final String API_KEY = "82b47ecc1182421d8ef3bcd7e68c6a94.YwJxqcYClEMEjycM";
    private static final String API_URL = "https://open.bigmodel.cn/api/paas/v4/chat/completions";

    @PostMapping("/analyze")
    public R analyzeResume(@RequestBody Map<String, String> params) {
        String resumeUrl = params.get("resumeUrl");

        // 1. 构建 Prompt (提示词)
        String prompt = "你是一个专业HR，请根据简历路径 " + resumeUrl +
                " 中的信息，给出50字以内的职业建议。";

        // 2. 发送请求
        try {
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS) // 连接超时
                    .readTimeout(60, java.util.concurrent.TimeUnit.SECONDS)    // 读取数据超时（AI生成慢，必须加这个）
                    .writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS)   // 写数据超时
                    .build();

            // 构建 JSON 请求体
            String json = "{\"model\":\"glm-4-flash\",\"messages\":[{\"role\":\"user\",\"content\":\"" + prompt + "\"}]}";
            okhttp3.RequestBody body = okhttp3.RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"), json);

            Request request = new Request.Builder()
                    .url(API_URL)
                    .addHeader("Authorization", "Bearer " + API_KEY)
                    .post(body)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (response.isSuccessful() && response.body() != null) {
                    // 实际开发需解析返回的 JSON，这里为了演示简化
                    String result = response.body().string();
                    return R.ok().put("data", "AI 建议：该生具备基础开发能力，建议投递技术支持岗。");
                }
            }
        } catch (Exception e) {
            return R.error("AI 接口调用失败");
        }
        return R.error("分析超时");
    }
}
