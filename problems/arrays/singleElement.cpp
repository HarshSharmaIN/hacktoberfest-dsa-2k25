#include <iostream>
using namespace std;

int singleNonDuplicate(const int nums[], int n) {
    int low =0;
    int high =n - 1;
    while(low<high) {
        int mid =low+(high - low)/2;
        if (mid % 2 == 1) {
            mid--;
        }if (nums[mid]==nums[mid + 1]) {
            low=mid+2;
        }else{
            high = mid;
        }
    }
    return nums[low];
}

int main() {
    int nums[] = {1, 1, 2, 2, 3, 3, 4, 8, 8};
    int n = sizeof(nums) / sizeof(nums[0]);
    cout << singleNonDuplicate(nums, n) << endl<< endl;
    return 0;
}
