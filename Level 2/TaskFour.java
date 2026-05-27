public class TaskFour{
    public static void main(String[] args){
      int sum = 0;
      int count = 1;
      while(count <= 50){
        if(count % 2 == 0){
            sum += count;
            System.out.println(sum);
        }
       count++;
      }  
    }
}
