package com.letcafe.api.http;

import com.alibaba.cloud.ai.graph.exception.GraphRunnerException;
import com.alibaba.fastjson.JSONObject;
import com.letcafe.agent.CommonAIAgent;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
public class IndexController {


    @Autowired
    private CommonAIAgent commonAIAgent;

    /**
     * 首页 - 重定向到静态页面
     */
    @GetMapping("/")
    public void index(HttpServletResponse response) throws IOException {
        log.warn("[INFO] 访问首页");
        response.sendRedirect("/index.html");
    }

    @GetMapping("/ai")
    public String ai(HttpServletResponse response) throws GraphRunnerException {
        AssistantMessage assistantMessage = commonAIAgent.getInstance().call("hello");
        return JSONObject.toJSONString(assistantMessage);
    }

    /**
     * GET 接口 - 获取旅游目的地信息
     */
    @GetMapping("/api/destination")
    @ResponseBody
    public Map<String, Object> getDestination(@RequestParam String name) {
        log.info("获取目的地信息: {}", name);
        Map<String, Object> result = new HashMap<>();
        result.put("name", name);
        result.put("description", name + " 是一个美丽的旅游目的地！");
        result.put("rating", 4.8);
        result.put("price", "¥8,999 起");
        return result;
    }

    /**
     * POST 接口 - 提交旅游预订
     */
    @PostMapping("/api/booking")
    @ResponseBody
    public Map<String, Object> submitBooking(@RequestParam String destination,
                                              @RequestParam String username,
                                              @RequestParam String date) {
        log.info("收到预订请求 - 目的地: {}, 用户: {}, 日期: {}", destination, username, date);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "预订成功！");
        result.put("bookingId", "BK" + System.currentTimeMillis());
        result.put("destination", destination);
        result.put("username", username);
        result.put("date", date);
        return result;
    }
}
