public class Forecast{
    static double calculateAmount(double principal, double growthRate, int years){
        if (years==0){
            return principal;
        }
        return calculateAmount(
                principal+(principal*growthRate),
                growthRate,
                years-1
        );
    }
    public static void main(String[] args){
        double principal = 10000;
        double growthRate = 0.10;
        int years=3;
        double futureAmount=
                calculateAmount(principal, growthRate, years);
        System.out.println("Future Value = " +futureAmount);
    }
}