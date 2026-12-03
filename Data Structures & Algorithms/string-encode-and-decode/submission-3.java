class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while(true) {
            if(i >= str.length()) break;
            StringBuilder sb = new StringBuilder();
            while(str.charAt(i) != '#') {
                sb.append(str.charAt(i));
                i++;
            }
            int length = Integer.parseInt(sb.toString());
            i += 1;
            sb = new StringBuilder();
            while (length -- > 0) {
                sb.append(str.charAt(i));
                i++;
            }
            res.add(sb.toString());
        }
        return res;
    }
}
