package com.cymetrics.commondeps.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.TextNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class JsonUtils {
    private static final Logger logger = LoggerFactory.getLogger(JsonUtils.class);

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String objectToJson(Object data) {
        if (data == null) {
            throw new IllegalArgumentException("Input data must be an object");
        }
        try {
            if (data instanceof String) {
                return TextNode.valueOf((String) data).toString();
            } else if (data instanceof Number || data instanceof Boolean) {
                return data.toString();
            } else {
                return MAPPER.writeValueAsString(data);
            }
        } catch (JsonProcessingException e) {
            logger.error("Error processing JSON: {}", data, e);
            throw new RuntimeException("Failed to convert object to JSON", e);
        }
    }

    public static <T> T jsonToPojo(String jsonData, Class<T> beanType) {
        try {
            return MAPPER.readValue(jsonData, beanType);
        } catch (JsonProcessingException e) {
            logger.error("Error processing JSON: {}", jsonData, e);
            throw new RuntimeException("Failed to convert JSON to POJO", e);
        }
    }


    public static <T> List<T> jsonToList(String jsonData, Class<T> beanType) {
        JavaType javaType = MAPPER.getTypeFactory().constructParametricType(List.class, beanType);
        try {
            return MAPPER.readValue(jsonData, javaType);
        } catch (JsonProcessingException e) {
            logger.error("Error processing JSON: {}", jsonData, e);
            throw new RuntimeException("Failed to convert JSON to List", e);
        }
    }

}
