package com.cymetrics.commondeps.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JsonUtilsTest {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static class TestBean {
        private String name;
        private int age;

        // Getters and setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
        public int getAge() {
            return age;
        }
        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            TestBean testBean = (TestBean) obj;
            return age == testBean.age && name.equals(testBean.name);
        }
    }

    static class TestObject {
        private String name;
        private int value;

        public TestObject(String name, int value) {
            this.name = name;
            this.value = value;
        }

        // getters 和 setters
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;
        }
    }

    private TestBean testBean;
    private String testBeanJson;

    @BeforeEach
    public void setUp() throws JsonProcessingException {
        testBean = new TestBean();
        testBean.setName("John Doe");
        testBean.setAge(30);
        testBeanJson = MAPPER.writeValueAsString(testBean);
    }

    @Test
    public void testObjectToJson() {
        String json = JsonUtils.objectToJson(testBean);
        assertEquals(testBeanJson, json);
    }

    @Test
    public void testObjectToJsonNull() {
        assertThrows(RuntimeException.class, () -> {
            JsonUtils.objectToJson(null);
        });
    }

    @Test
    void testObjectToJson_stringInput() {
        String result = JsonUtils.objectToJson("abc");
        assertEquals("\"abc\"", result);
    }

    @Test
    void testObjectToJson_objectInput() {
        TestObject testObject = new TestObject("test", 42);
        String result = JsonUtils.objectToJson(testObject);
        assertEquals("{\"name\":\"test\",\"value\":42}", result);
    }

    @Test
    void testObjectToJson_jsonProcessingException() {
        Object unserializableObject = new Object() {
            @Override
            public String toString() {
                throw new RuntimeException("toString() exception");
            }
        };
        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> JsonUtils.objectToJson(unserializableObject),
                "Expected objectToJson() to throw, but it didn't"
        );
        assertTrue(thrown.getMessage().contains("Failed to convert object to JSON"));
    }

    @Test
    void testObjectToJson_numberInput() {
        String result = JsonUtils.objectToJson(123);
        assertEquals("123", result);
    }

    @Test
    void testObjectToJson_booleanInput() {
        String resultTrue = JsonUtils.objectToJson(true);
        assertEquals("true", resultTrue);

        String resultFalse = JsonUtils.objectToJson(false);
        assertEquals("false", resultFalse);
    }

    @Test
    public void testJsonToPojo() {
        TestBean bean = JsonUtils.jsonToPojo(testBeanJson, TestBean.class);
        assertEquals(testBean, bean);
    }

    @Test
    public void testJsonToPojoInvalidJson() {
        String invalidJson = "invalid json";
        assertThrows(RuntimeException.class, () -> {
            JsonUtils.jsonToPojo(invalidJson, TestBean.class);
        });
    }

    @Test
    public void testJsonToList() {
        List<TestBean> beanList = Arrays.asList(testBean, testBean);
        String jsonList = JsonUtils.objectToJson(beanList);
        List<TestBean> result = JsonUtils.jsonToList(jsonList, TestBean.class);
        assertEquals(beanList, result);
    }

    @Test
    public void testJsonToListInvalidJson() {
        String invalidJson = "invalid json";
        assertThrows(RuntimeException.class, () -> {
            JsonUtils.jsonToList(invalidJson, TestBean.class);
        });
    }
}
