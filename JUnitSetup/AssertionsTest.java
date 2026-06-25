public class AssertionsTest{
    public static void main(String[]args){
        if (2+3==5){
            System.out.println("Assert Equals Passed");
        }
        if(5>3){
            System.out.println("Assert True Passed");
        }
        if(!(5<3)){
            System.out.println("Assert False Passed");
        }
        String value=null;
        if (value==null) {
            System.out.println("Assert Null Passed");
        }
        Object obj = new Object();
        if (obj!= null) {
            System.out.println("Assert Not Null Passed");
        }
    }
}