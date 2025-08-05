import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()_+-=[]{}|;:,.<>?";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1: generatePassword(scanner); break;
                case 2: checkPasswordStrength(scanner); break;
                case 3: 
                    System.out.println("🔒 Stay secure! Goodbye!");
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
    
    public static void displayMenu() {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("      PASSWORD GENERATOR & CHECKER");
        System.out.println("=".repeat(45));
        System.out.println("1. Generate Secure Password");
        System.out.println("2. Check Password Strength");
        System.out.println("3. Exit");
        System.out.println("=".repeat(45));
        System.out.print("Enter your choice: ");
    }
    
    public static void generatePassword(Scanner scanner) {
        System.out.println("\n🔐 PASSWORD GENERATOR");
        System.out.println("-".repeat(30));
        
        System.out.print("Enter password length (8-50): ");
        int length = scanner.nextInt();
        
        if (length < 8 || length > 50) {
            System.out.println("❌ Invalid length! Using default length of 12.");
            length = 12;
        }
        
        System.out.print("Include uppercase letters? (y/n): ");
        boolean includeUpper = scanner.next().toLowerCase().startsWith("y");
        
        System.out.print("Include numbers? (y/n): ");
        boolean includeNumbers = scanner.next().toLowerCase().startsWith("y");
        
        System.out.print("Include symbols? (y/n): ");
        boolean includeSymbols = scanner.next().toLowerCase().startsWith("y");
        
        String password = createPassword(length, includeUpper, includeNumbers, includeSymbols);
        
        System.out.println("\n✅ Generated Password:");
        System.out.println("┌" + "─".repeat(password.length() + 2) + "┐");
        System.out.println("│ " + password + " │");
        System.out.println("└" + "─".repeat(password.length() + 2) + "┘");
        
        int strength = calculateStrength(password);
        displayStrengthResult(strength, password);
    }
    
    public static String createPassword(int length, boolean includeUpper, 
                                      boolean includeNumbers, boolean includeSymbols) {
        StringBuilder charset = new StringBuilder(LOWERCASE);
        
        if (includeUpper) charset.append(UPPERCASE);
        if (includeNumbers) charset.append(NUMBERS);
        if (includeSymbols) charset.append(SYMBOLS);
        
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(charset.length());
            password.append(charset.charAt(randomIndex));
        }
        
        return password.toString();
    }
    
    public static void checkPasswordStrength(Scanner scanner) {
        System.out.println("\n🔍 PASSWORD STRENGTH CHECKER");
        System.out.println("-".repeat(35));
        System.out.print("Enter password to check: ");
        scanner.nextLine();
        String password = scanner.nextLine();
        
        int strength = calculateStrength(password);
        displayStrengthResult(strength, password);
        
        System.out.println("\n📊 DETAILED ANALYSIS:");
        System.out.println("-".repeat(25));
        System.out.println("Length: " + password.length() + " characters");
        System.out.println("Has lowercase: " + (hasLowercase(password) ? "✅" : "❌"));
        System.out.println("Has uppercase: " + (hasUppercase(password) ? "✅" : "❌"));
        System.out.println("Has numbers: " + (hasNumbers(password) ? "✅" : "❌"));
        System.out.println("Has symbols: " + (hasSymbols(password) ? "✅" : "❌"));
        
        System.out.println("\n💡 RECOMMENDATIONS:");
        giveRecommendations(password);
    }
    
    public static int calculateStrength(String password) {
        int score = 0;
        
        if (password.length() >= 8) score += 25;
        if (password.length() >= 12) score += 25;
        if (hasLowercase(password)) score += 10;
        if (hasUppercase(password)) score += 10;
        if (hasNumbers(password)) score += 15;
        if (hasSymbols(password)) score += 15;
        
        return Math.min(score, 100);
    }
    
    public static void displayStrengthResult(int strength, String password) {
        System.out.println("\n📈 PASSWORD STRENGTH: " + strength + "/100");
        
        String strengthLevel;
        String color;
        if (strength >= 80) {
            strengthLevel = "VERY STRONG";
            color = "🟢";
        } else if (strength >= 60) {
            strengthLevel = "STRONG";
            color = "🟡";
        } else if (strength >= 40) {
            strengthLevel = "MODERATE";
            color = "🟠";
        } else {
            strengthLevel = "WEAK";
            color = "🔴";
        }
        
        System.out.println("Status: " + color + " " + strengthLevel);
        
        System.out.print("Strength Bar: [");
        int bars = strength / 10;
        for (int i = 0; i < 10; i++) {
            if (i < bars) {
                System.out.print("█");
            } else {
                System.out.print("░");
            }
        }
        System.out.println("]");
    }
    
    public static void giveRecommendations(String password) {
        if (password.length() < 8) {
            System.out.println("• Use at least 8 characters");
        }
        if (password.length() < 12) {
            System.out.println("• Consider using 12+ characters for better security");
        }
        if (!hasUppercase(password)) {
            System.out.println("• Add uppercase letters (A-Z)");
        }
        if (!hasLowercase(password)) {
            System.out.println("• Add lowercase letters (a-z)");
        }
        if (!hasNumbers(password)) {
            System.out.println("• Add numbers (0-9)");
        }
        if (!hasSymbols(password)) {
            System.out.println("• Add special symbols (!@#$%^&*)");
        }
        if (hasRepeatedChars(password)) {
            System.out.println("• Avoid repeated characters");
        }
    }
    
    public static boolean hasLowercase(String password) {
        return password.matches(".*[a-z].*");
    }
    
    public static boolean hasUppercase(String password) {
        return password.matches(".*[A-Z].*");
    }
    
    public static boolean hasNumbers(String password) {
        return password.matches(".*[0-9].*");
    }
    
    public static boolean hasSymbols(String password) {
        return password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{}|;:,.<>?].*");
    }
    
    public static boolean hasRepeatedChars(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            if (password.charAt(i) == password.charAt(i + 1) && 
                password.charAt(i) == password.charAt(i + 2)) {
                return true;
            }
        }
        return false;
    }
}