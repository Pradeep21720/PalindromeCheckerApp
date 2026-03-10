import java.util.*;

// ===== Palindrome Strategy Interface =====
interface PalindromeStrategy {
    boolean isPalindrome(String str);
}

// ===== Stack-Based Strategy =====
class StackStrategy implements PalindromeStrategy {
    private String normalize(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    @Override
    public boolean isPalindrome(String str) {
        String normalized = normalize(str);
        Stack<Character> stack = new Stack<>();

        for (char ch : normalized.toCharArray()) {
            stack.push(ch);
        }

        for (char ch : normalized.toCharArray()) {
            if (stack.pop() != ch) return false;
        }
        return true;
    }
}

// ===== Deque-Based Strategy =====
class DequeStrategy implements PalindromeStrategy {
    private String normalize(String str) {
        return str.replaceAll("\\s+", "").toLowerCase();
    }

    @Override
    public boolean isPalindrome(String str) {
        String normalized = normalize(str);
        Deque<Character> deque = new ArrayDeque<>();

        for (char ch : normalized.toCharArray()) {
            deque.addLast(ch);
        }

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) return false;
        }
        return true;
    }
}

// ===== Context to Inject Strategy =====
class PalindromeContext {
    private PalindromeStrategy strategy;

    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }

    public boolean executeStrategy(String str) {
        if (strategy == null) throw new IllegalStateException("Strategy not set!");
        return strategy.isPalindrome(str);
    }
}

// ===== Main Class =====
public class PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PalindromeContext context = new PalindromeContext();

        System.out.println("Enter a string to check palindrome:");
        String input = scanner.nextLine();

        System.out.println("Choose strategy: 1 = Stack, 2 = Deque");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> context.setStrategy(new StackStrategy());
            case 2 -> context.setStrategy(new DequeStrategy());
            default -> {
                System.out.println("Invalid choice, using default Stack strategy.");
                context.setStrategy(new StackStrategy());
            }
        }

        if (context.executeStrategy(input)) {
            System.out.println("The string is a palindrome!");
        } else {
            System.out.println("The string is NOT a palindrome.");
        }

        scanner.close();
    }
}