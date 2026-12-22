class Solution {
    public String removeDuplicates(String s) {
         StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Check the top element
            if (stack.length() > 0 &&
                stack.charAt(stack.length() - 1) == ch) {

                // Remove adjacent duplicate
                stack.deleteCharAt(stack.length() - 1);

            } else {

                // Push character
                stack.append(ch);
            }
        }

        return stack.toString();
    }
}