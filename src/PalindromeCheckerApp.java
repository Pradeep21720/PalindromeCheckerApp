import java.util.*;

// ===== Strategy Interface =====
interface PalindromeStrategy {
    boolean isPalindrome(String str);
}

// ===== Stack Strategy =====
class StackStrategy implements PalindromeStrategy {
    private String normalize(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    @Override
    public boolean isPalindrome(String str) {
        String normalized = normalize(str);
        Stack<Character> stack = new Stack<>();
        for (char ch : normalized.toCharArray()) stack.push(ch);
        for (char ch : normalized.toCharArray()) if (stack.pop() != ch) return false;
        return true;
    }
}

// ===== Deque Strategy =====
class DequeStrategy implements PalindromeStrategy {
    private String normalize(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    @Override
    public boolean isPalindrome(String str) {
        String normalized = normalize(str);
        Deque<Character> deque = new ArrayDeque<>();
        for (char ch : normalized.toCharArray()) deque.addLast(ch);
        while (deque.size() > 1)
            if (!deque.removeFirst().equals(deque.removeLast())) return false;
        return true;
    }
}

// ===== Two-Pointer Strategy =====
class TwoPointerStrategy implements PalindromeStrategy {
    private String normalize(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    @Override
    public boolean isPalindrome(String str) {
        String normalized = normalize(str);
        int left = 0, right = normalized.length() - 1;
        while (left < right) if (normalized.charAt(left++) != normalized.charAt(right--)) return false;
        return true;
    }
}

// ===== Context =====
class PalindromeContext {
    private PalindromeStrategy strategy;
    public void setStrategy(PalindromeStrategy strategy) { this.strategy = strategy; }
    public boolean executeStrategy(String str) { return strategy.isPalindrome(str); }
}

// ===== Main Class =====
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        System.out.println("Enter a string to check palindrome performance:");
        input = scanner.nextLine();

        // Create strategies
        Map<String, PalindromeStrategy> strategies = new LinkedHashMap<>();
        strategies.put("Stack", new StackStrategy());
        strategies.put("Deque", new DequeStrategy());
        strategies.put("Two-Pointer", new TwoPointerStrategy());

        System.out.println("\nPalindrome Check Results & Execution Time (ns):");
        for (Map.Entry<String, PalindromeStrategy> entry : strategies.entrySet()) {
            PalindromeContext context = new PalindromeContext();
            context.setStrategy(entry.getValue());

            long startTime = System.nanoTime();
            boolean result = context.executeStrategy(input);
            long endTime = System.nanoTime();
            long duration = endTime - startTime;

            System.out.printf("%-12s -> Result: %-5s | Time: %d ns%n",
                    entry.getKey(), result, duration);
        }

        scanner.close();
    }
}