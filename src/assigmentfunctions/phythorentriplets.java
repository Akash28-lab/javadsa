package assigmentfunctions;

public class phythorentriplets {
    // Java program to find if a Pythagorean triplet exists
// by exploring all triplets
        static boolean pythagoreanTriplet(int[] arr) {
            int n = arr.length;

            // Exploring all possible triplets
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    for (int k = j + 1; k < n; k++) {

                        // Calculate square of array elements
                        int x = arr[i] * arr[i];
                        int y = arr[j] * arr[j];
                        int z = arr[k] * arr[k];

                        // If these integers form Pythagorean triplet then
                        // return true
                        if (x == y + z || y == x + z || z == x + y)
                            return true;
                    }
                }
            }

            return false;
        }
        static boolean printTriplet(int[] arr) {
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);

            }
            return false;
        }

        public static void main(String[] args) {
            int[] arr = {3, 1, 4, 6, 5,5,6,999};

            System.out.println(pythagoreanTriplet(arr));;
            System.out.println(printTriplet(arr));
        }
    }

