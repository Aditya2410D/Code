public class StringLength {
    public static void main(String[] args) {

        String str = "Java";

        int count = 0;

        char arr[] = str.toCharArray();

        for (int i = 0; ; i++) {

            if (i == str.length()) {
                break;
            }

            count++;
        }

        System.out.println("String Length: " + count);
    }
}