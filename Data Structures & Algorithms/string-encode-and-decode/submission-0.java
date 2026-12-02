class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String s : strs) {
            int length = s.length();
            sb.append(length);
            sb.append("#");
            sb.append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i = 0;
        while(true) {
            if(i >= str.length()) break;
            StringBuilder lengthString = new StringBuilder();
            while(str.charAt(i) != '#') {
                lengthString.append(str.charAt(i));
                i += 1;
            }
            int length = Integer.parseInt(lengthString.toString());
            i += 1;
            StringBuilder sb = new StringBuilder();
            while(length != 0) {
                sb.append(str.charAt(i));
                i += 1;
                length -= 1;
            }
            list.add(sb.toString());
        }
        return list;
    }
}
