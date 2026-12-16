
class Solution {
    public int[][] flipAndInvertImage(int[][] image) {

        int m = image.length;
        int n = image[0].length;

        for (int i = 0; i < m; i++) {

            // Reverse each row
            int left = 0;
            int right = n - 1;

            while (left <= right) {

                int temp = image[i][left];
                image[i][left] = image[i][right];
                image[i][right] = temp;

                left++;
                right--;
            }

            // Flip 0 to 1 and 1 to 0
            for (int j = 0; j < n; j++) {
                image[i][j] = 1 - image[i][j];
            }
        }

        return image;
    }
}
