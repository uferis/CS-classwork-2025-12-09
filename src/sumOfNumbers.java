public class sumOfNumbers {

    public static int sumNumbers(String text){
        int sum = 0;
        String numbers = "0"; // can't be an empty string, because Integer.parseInt() requires a digit
        for(int i = 0; i < text.length(); i++){
            if(Character.isDigit(text.charAt(i))){
                numbers += Character.toString(text.charAt(i));
            } else {
                sum += Integer.parseInt(numbers);
                numbers = "0";
            }
        }
        sum += Integer.parseInt(numbers);
        //System.out.println(numbers);
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumNumbers("abc123xyz"));
        System.out.println(sumNumbers("aa11b33"));
        System.out.println(sumNumbers("7 11"));
    }
}
