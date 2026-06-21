public class HelloSourav {
    /**
     * @param args
     */
    public static void main(String[] args) {

        String s = "sourav sengupta @#$%"; 
        String reversed = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed = reversed + s.charAt(i);
        }
        System.out.println(reversed);
    }

}
