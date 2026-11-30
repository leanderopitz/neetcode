// Repetition 5
class Solution {

    public String encode(List<String> strs) {
        String encode = "";
        for (int i = 0; i < strs.size(); i++) {
            encode += strs.get(i).length();
            encode += "#";
            encode += strs.get(i);
        }
        return encode;
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int counterStart = 0;
        while (counterStart < str.length()) {
            int counterEnd = str.indexOf('#', counterStart);
            int number = Integer.parseInt(str.substring(counterStart, counterEnd));
            counterStart = counterEnd + 1;
            counterEnd++;
            result.add(str.substring(counterStart, counterStart + number));
            counterStart += number;
            counterEnd += number;
        }
        return result;
    }
}
