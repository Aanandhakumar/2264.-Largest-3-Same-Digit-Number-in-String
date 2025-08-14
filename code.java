//2264. Largest 3-Same-Digit Number in String in java...

// Given a string num representing a large integer, return the largest 3-same-digit number 


class Solution {
    public String largestGoodInteger(String num) {
        String ans = ""; 
        for (int i = 0; i  < num.length()-2; i++) {
            // Check if three consecutive digits are same
            if (num.charAt(i) == num.charAt(i + 1) && num.charAt(i) == num.charAt(i + 2)) {
                String triplet = num.substring(i, i + 3); // Get substring of length 3
                if (triplet.compareTo(ans) > 0) { // Compare lexicographically
                    ans = triplet;
                }
            }
        }
        return ans;
    }
}
// Time Complexity: O(n), where n is the length of the string num.
// Space Complexity: O(1), since we are using a constant amount of space 




// Alternative solution using predefined numbers
class Solution {
    public String largestGoodInteger(String num) {
     String[] numbers={"999","888","777","666","555","444","333","222","111","000"};
     for(String i:numbers){
        if(num.contains(i)){
            return i;
        }
     }
     return "";

    }
}
// Time Complexity: O(n), where n is the length of the string num.
// Space Complexity: O(1), since we are using a constant amount of space 