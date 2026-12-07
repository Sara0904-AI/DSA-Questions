class Solution {
    public int minimumBuckets(String h) {
        return ("H" + h + "H").contains("HHH") ? -1 : h.replace("H.H", "  ").length() - h.replace("H", "").length();
    }
}