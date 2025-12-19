
    class Counter {
        private static int count = 0;
        Counter() {
            count++;
        }
        public static int getCount() {
            return count;
        }
    }
    public class Q2 {
        public static void main(String[] args) {
            // create some objects
            Counter obj1 = new Counter();
            Counter obj2 = new Counter();
            Counter obj3 = new Counter();

            // display number of objects created
            System.out.println("Number of objects created: " + Counter.getCount());
        }
    }
