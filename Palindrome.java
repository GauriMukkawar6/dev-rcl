public class Palindrome{

    public static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }
        int original = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        int count = 0;
        int current = 0;

        System.out.println("First 5 palindrome numbers:");
        while (count < 5) {
            if (isPalindrome(current)) {
                System.out.println(current);
                count++;
            }
            current++;
        }
    }
}		
