public class Q1 {
        public static void main(String[] args) {
                    int even = 0, odd = 0;
                    for (String arg : args) {
                        int num = Integer.parseInt(arg);
                        if (num % 2 == 0) even++;
                        else odd++;
                    }
                    System.out.println("Even: " + even);
                    System.out.println("Odd: " + odd);
                }
            }
