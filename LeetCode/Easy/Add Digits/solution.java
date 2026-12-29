// class Solution {
//     public int addDigits(int num) {
//         while(num>=10){
//         int sum=0;
//         while(num>0){
//             int dig = num%10;
//             sum+=dig;
//             num=num/10;
//         }
//         num=sum;
//         }
//         return num;
//     } 
// }


//recursion
class Solution {
    public int addDigits(int num) {
        if (num < 10) return num;
        return addDigits(num / 10 + num % 10);
    }
}
