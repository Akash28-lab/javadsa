package loops;

public class prime {
        public static void main(String[] args) {
            int num = 29;  // Change this number to test other values
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false; // numbers <= 1 are not prime
            } else {
                for (int i = 2; i <= num / 2; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime)
                System.out.println(num + " is a prime number.");
            else
                System.out.println(num + " is not a prime number.");
        }
    }


