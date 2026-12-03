public class ForeachLoop {
    static void Sum(int[] arr){
        int sum=0;
        for(int num:arr){
            sum+=num;

        }
        System.out.println(sum);
    }
    static void Character(char[] arr){
        char target='a';
        int count=0;
        for(char c:arr){
            if(target==c){
                count++;

            }

        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        int[] numbers={1,3,4,5,6,7,9,8};
        Sum(numbers);
        char[] letters={'a','b','c','a','a','b','a'};
        Character(letters);
//        for(double num:numbers){
//            System.out.println(num);
//        }
    }
}
