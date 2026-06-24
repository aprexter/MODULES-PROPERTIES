package Modulus;

public class ModuloAsArray {
    public static void main(String[] args) {
        //NO. is as given as array
        int  a[]={2,3,5,7,1,8,9,0,3,5,4,2,3,9,2,1,0};
        int power=1;
        int ans=0;
        int p=6;
        for(int i=a.length-1;i>=0;i--){

//            for(int j=0;j<a.length-i-1;j++){
//                power=(power*10)%p;
//            }
            ans=(ans+(a[i]%p*power%p)%p)%p;

            power=(power*10)%p;

        }
        System.out.println(ans);
    }
}
