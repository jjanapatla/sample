package bdddemo.com;

public class mytest {
    public static void main(String args[]){
        int num, revnum, modnum;
        num = 1234;
        revnum = 0;
        System.out.println("The Original number is: " + num);
        while (num != 0){
            modnum = num%10;
            revnum = revnum * 10 + modnum;
            num = num/10;
        }
        System.out.println("The reversed number is : " + revnum);
    }
}
