import java.util.HashSet;
import java.util.Set;

public class OTPGenerator {
    public static void main(String[] args) {
        String[] otps = new String[10];
        for (int i = 0; i < 10; i++) {
            otps[i] = generateOTP();
            System.out.println("Generated OTP: " + otps[i]);
        }
        System.out.println("All unique? " + areUnique(otps));
    }

    public static String generateOTP() {
        int otp = (int) (Math.random() * 900000) + 100000;
        return String.valueOf(otp);
    }

    public static boolean areUnique(String[] otps) {
        Set<String> set = new HashSet<>();
        for (String s : otps) {
            if (!set.add(s)) {
                return false;
            }
        }
        return true;
    }
}
