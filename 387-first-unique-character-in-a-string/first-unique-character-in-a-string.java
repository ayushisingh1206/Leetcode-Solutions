class Solution {
    public int firstUniqChar(String s) {
        // Sabse chhota (pehle aane wala) unique index store karne ke liye
        int ans = Integer.MAX_VALUE;
        
        // 'a' se 'z' tak (26 letters) loop chalayenge, jo constant time lega
        for (char c = 'a'; c <= 'z'; c++) {
            // indexOf() character ka pehla index deta hai
            int index = s.indexOf(c);
            
            // Agar character string mein hai aur uska pehla aur aakhiri index same hai,
            // toh iska matlab woh sirf ek baar aaya hai (unique hai)
            if (index != -1 && index == s.lastIndexOf(c)) {
                // Sabhi unique characters mein se sabse pehle aane wale ka index save karein
                ans = Math.min(ans, index);
            }
        }

        // Agar ans abhi bhi Integer.MAX_VALUE hai, toh string mein koi unique character nahi hai
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }   
}
