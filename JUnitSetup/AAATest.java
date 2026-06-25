public class AAATest{
    static int multiply(int a, int b){
        return a * b;
    }
    public static void main(String[] args) {
        int num1 = 2;
        int num2 = 5;
        int result =
                multiply(
                        num1,
                        num2
                );

        if(result == 10){

            System.out.println(
                    "AAA Test Passed"
            );

        }

    }
}