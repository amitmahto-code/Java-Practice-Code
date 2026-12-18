public class StrBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append("amit");
        System.out.println(sb);

        System.out.println(sb.capacity());

        int number = sb.length();
        System.out.println(number);

        System.out.println(sb.isEmpty());
        
        sb.insert(4, " mahto");
        System.out.println(sb);

        String naam = sb.toString();
        System.out.println(naam);
    }
}
