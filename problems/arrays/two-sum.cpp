#include <iostream>
#include <vector>
#include <unordered_map>
using namespace std;

/**
 * Finds indices of two numbers in nums that add up to target.
 * @param nums vector of integers
 * @param target the sum to find
 * @return vector of two indices if found, empty vector otherwise
 */
vector<int> twoSum(const vector<int>& nums, int target) {
    unordered_map<int, int> mp; // map from value to its index
    for (int i = 0; i < nums.size(); i++) {
        int complement = target - nums[i];
        if (mp.find(complement) != mp.end()) {
            // Found the pair
            return {mp[complement], i};
        }
        mp[nums[i]] = i; // store index of current element
    }
    return {}; // no pair found
}

int main() {
    int n, target;
    cout << "Enter number of elements: ";
    cin >> n;

    vector<int> nums(n);
    cout << "Enter elements separated by space: ";
    for (int i = 0; i < n; i++) cin >> nums[i];

    cout << "Enter target sum: ";
    cin >> target;

    vector<int> result = twoSum(nums, target);
    if (!result.empty()) {
        cout << "Indices of numbers that add up to " << target << ": "
             << result[0] << " and " << result[1] << endl;
        cout << "Numbers are: " << nums[result[0]] << " and " << nums[result[1]] << endl;
    } else {
        cout << "No solution found!" << endl;
    }

    return 0;
}
