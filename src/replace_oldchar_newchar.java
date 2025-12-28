public class replace_oldchar_newchar {

    public static void main(String[] args) throws Exception {
        
        // B is capital
        String fruit = "Banana";

        // Replace character 'a' with character 'o'
        String fruitWithLetter_A_replacedWith_O = fruit.replace('a', 'o');


        // Print the results
        System.out.println("The fruit: \"" + fruit + "\"");
        System.out.println("The fruit \"" + fruit + "\" with character \"a\" replaced with character \"o\": " + fruitWithLetter_A_replacedWith_O);

    }
}
