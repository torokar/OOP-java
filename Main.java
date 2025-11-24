public class Main {
    public static void main(String[] args) {
        String[] numbers = {"1010", "1100", "1111", "10000"};
        
        BinarySequenceAnalyzer analyzer = new BinarySequenceAnalyzer(numbers);
        
        System.out.println(analyzer.getInfo());
        
        String result = analyzer.checkOrder();
        System.out.println("Результат: " + result);
        
        //1
        int[] decimals = analyzer.getDecimals();
        System.out.print("Десятичные: ");
        for (int num : decimals) {
            System.out.print(num + " ");
        }
    }
}