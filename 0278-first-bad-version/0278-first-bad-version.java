/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int ans = 0;

        int low = 1;
        int high = n;

        while(low <= high){

        int mid = low + (high-low)/2 ;

        if(isBadVersion(mid) == true && isBadVersion(mid-1) != true) {
            ans = mid;
            break;
        }
        else if(isBadVersion(mid) == false) low = mid + 1;
        else high = mid-1;

        }

        return ans;
    }
}