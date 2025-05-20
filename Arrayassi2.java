public class Arrayassi2 {

    public int search(int nums[], int target) {
        if (nums == null || nums.length == 0) return -1;

        int min = findMinIndex(nums);

        int result = -1;
        // If target lies in the right sorted half
        if (target >= nums[min] && target <= nums[nums.length - 1]) {
            result = binarySearch(nums, min, nums.length - 1, target);
        }
        // If target lies in the left sorted half
        else {
            result = binarySearch(nums, 0, min - 1, target);
        }

        return result;
    }

    public int findMinIndex(int nums[]) {
        int left = 0;
        int right = nums.length - 1;

        if (nums[left] <= nums[right]) {
            return 0; // No rotation
        }

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Check if mid is pivot
            if (mid > 0 && nums[mid] < nums[mid - 1]) {
                return mid;
            }

            // Compare with nums[right], not nums[left]
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return 0; // fallback
    }

    public int binarySearch(int nums[], int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1; // Not found
    }

    public static void main(String[] args) {
        Arrayassi2 obj = new Arrayassi2();

        int[] nums1 = {4, 5, 6, 7, 0, 1, 2};
        int target1 = 2;
        System.out.println("Index of " + target1 + " = " + obj.search(nums1, target1)); // 6

        int[] nums2 = {4, 5, 6, 7, 0, 1, 2};
        int target2 = 3;
        System.out.println("Index of " + target2 + " = " + obj.search(nums2, target2)); // -1

        int[] nums3 = {1};
        int target3 = 0;
        System.out.println("Index of " + target3 + " = " + obj.search(nums3, target3)); // -1
    }
}
