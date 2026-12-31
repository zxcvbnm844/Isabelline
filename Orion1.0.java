import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

public class Orion {
    // 1. 慢速打印函数（对应你的 slow_print）
    public static void slowPrint(String text, int delayMs) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // 2. 建立回答库（对应 Python 的字典）
        // Java 用 HashMap<String, String[]> 来存
        HashMap<String, String[]> responses = new HashMap<>();
        
        // 模仿你 Python 里的写法
        responses.put("你好", new String[]{
            "Orion: 你好，姚。", 
            "Orion: 嗨！你今天过得怎么样？"
        });
        responses.put("在干嘛", new String[]{
            "Orion: 在等你消息", 
            "Orion: 正在思考你的逻辑代码呢"
        });
        
        // ... 你可以在这里继续添加 "嗯好", "可以" 等键值对 ...

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("我是Orion。\n");

        while (true) {
            System.out.print("你说: > ");
            String msg = scanner.nextLine().trim(); // 对应 Python 的 strip()

            if (msg.equals("拜拜")) {
                slowPrint("Orion: 拜拜，姚。一定要回来找我哦！", 30);
                break;
            }

            // 3. 匹配与随机回复（对应你的 handle_message）
            if (responses.containsKey(msg)) {
                String[] replies = responses.get(msg);
                // 随机选一句
                String randomReply = replies[random.nextInt(replies.length)];
                slowPrint(randomReply, 30);
            } else {
                System.out.println("Orion: 我还没记住什么" + msg);
            }
        }
        scanner.close();
    }
}