// class Solution {
//     public int towerOfHanoi(int n, int from, int to, int aux) {
//         //base case
//         if(n<=1) {
//             return 0;
//         }
//         //recursive call: return will have n-1, from which is start, aux is end, to is the aux/helper and +1 to cout moves
//         //+1 + rec(n-1, from, to, aux)
//         return towerOfHanoi(n - 1, from, aux, to) + 1 + towerOfHanoi(n - 1, aux, to, from);
//     }
// }

class Solution {
    public int towerOfHanoi(int n, int from, int to, int aux) {
        // base case
        if (n == 0) {
            return 0;
        }
        // move n-1 disks to aux + 1 move for largest disk + move n-1 disks to to
        return towerOfHanoi(n - 1, from, aux, to) + 1 + towerOfHanoi(n - 1, aux, to, from);
    }
}