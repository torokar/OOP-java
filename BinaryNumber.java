public class BinaryNumber {
    private String binary;    
    private int decimal;      
    
    public BinaryNumber(String binaryStr) {
        this.binary = binaryStr;
        this.decimal = toDecimal(binaryStr);
    }

    private int toDecimal(String binaryStr) {
        return Integer.parseInt(binaryStr, 2);
    }

    public String getBinary() {
        return binary;
    }
    
    public int getDecimal() {
        return decimal;
    }

    public String toString() {
        return binary + " (в десятичной: " + decimal + ")";
    }
}