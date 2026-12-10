
public class Main {

    public static int calculateTotal(int price, int quantity) {
        int total = price * quantity;
        if (total >= 20000) {
            total = (int)total * 0.8;
        }else if (total >= 10000) {
            total = (int)total * 0.9;
        }
            
        return total;
    }

    public static void main(String[] args) {
        int result = calculateTotal(1000, 3);
        System.out.println("合計金額: " + result + "円");
    }
}
