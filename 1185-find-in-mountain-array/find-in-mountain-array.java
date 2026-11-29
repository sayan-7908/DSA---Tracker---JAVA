/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int peak = peak(mountainArr);

        int firstTry = firsttry(mountainArr, target, 0, peak);

        if(firstTry != -1){
            return firstTry;
        }else{
            return orderAgnostic(mountainArr, target, peak + 1, mountainArr.length() - 1);
        }
    }

    int peak(MountainArray mountainArr){
        int s = 0, e = mountainArr.length() - 1;

        while(s < e){
            int mid = s + (e - s) / 2;

            if(mountainArr.get(mid) > mountainArr.get(mid + 1)){
                e = mid;
            }else{
                s = mid + 1;
            }
        }
        return s;
    }

    int firsttry(MountainArray mountainArr, int target, int s, int e){
        while(s <= e){
            int mid = s + (e - s) / 2;

            if(mountainArr.get(mid) == target){
                return mid;
            }else if(mountainArr.get(mid) > target){
                e = mid - 1;
            }else{
                s = mid + 1;
            }
        }
        return -1;
    }

    int orderAgnostic(MountainArray mountainArr, int target, int s, int e){
        while(s <= e){
            int mid = s + (e - s) / 2;

            if(mountainArr.get(mid) == target){
                return mid;
            }else if(mountainArr.get(mid) > target){
                s = mid + 1;
            }else{
                e = mid - 1;
            }
        }
        return -1;
    }
}