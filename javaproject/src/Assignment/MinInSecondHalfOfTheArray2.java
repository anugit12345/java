package Assignment;

public class MinInSecondHalfOfTheArray2 {
    int[] a={1,2,3,5,7};
    int n=a.length/2;
  int min=a[n];
  {
  for(int i=n;i<a.length;i++){
     if(a[i]<min){
         min=a[i];
     }
  }
  System.out.println(min);
 }

}
