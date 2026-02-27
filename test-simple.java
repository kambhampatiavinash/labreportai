import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.data.message.AiMessage;

public class TestSimple {
    public static void main(String[] args) {
        try {
            GoogleAiGeminiChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey("AIzaSyDcCoTWZqW78lJ-7vSQZX5xKGLQ8tqDQOE")
                .modelName("gemini-1.5-flash-001")
                .build();
            
            String response = model.generate(AiMessage.user("Hello, test message")).content();
            System.out.println("SUCCESS: " + response);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
