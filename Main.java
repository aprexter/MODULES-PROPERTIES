package Modulus;
// FIND MODULUS OS A TO THE POWER GIVEN OF N  . WHICH IS GIVEN WITH P , USING MOD PROPERTIES TO MAKE SURE IT DOESN'T OVERFLOW
public class Main {
    static public int power(int a,int n,int p){
        int ans=1;
        for(int i=1;i<=n;i++){
            ans=(ans*a)%p;
        }
        return ans;
    }
    public static void main(String[] args) {
        int a=15;
        int n=16;
        int p=4;
        int x=power(a,n,p);
        
        System.out.println(x);
    }
}
