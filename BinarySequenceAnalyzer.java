public class BinarySequenceAnalyzer {
    private BinaryNumber[] numbers;  
    
    public BinarySequenceAnalyzer(String[] binaryStrings) {
        numbers = new BinaryNumber[binaryStrings.length];
        for (int i = 0; i < binaryStrings.length; i++) {
            numbers[i] = new BinaryNumber(binaryStrings[i]);
        }
    }
    

    public String checkOrder() {
        boolean up = true;   
        boolean down = true; 
        
        for (int i = 1; i < numbers.length; i++) {
            int now = numbers[i].getDecimal();
            int prev = numbers[i-1].getDecimal();
            
            if (now < prev) up = false;    
            if (now > prev) down = false;  
        }
        
        if (up) return "ВОЗРАСТАЕТ";
        if (down) return "УБЫВАЕТ";
        return "НЕ УПОРЯДОЧЕН";
    }
    
    public int[] getDecimals() {
        int[] result = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            result[i] = numbers[i].getDecimal();
        }
        return result;
    }

    public String getInfo() {
        String result = "Числа:\n";
        for (int i = 0; i < numbers.length; i++) {
            result += (i+1) + ". " + numbers[i] + "\n";
        }
        return result;
    }
}