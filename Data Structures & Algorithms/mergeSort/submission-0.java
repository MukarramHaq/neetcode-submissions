// Definition for a pair.
// class Pair {
//     public int key;
//     public String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {

    public List<Pair> mergeSort(List<Pair> pairs) {
        return mergeSortHelper(pairs, 0, pairs.size() - 1);
    }

    public List<Pair> mergeSortHelper(List<Pair> pairs, int l, int r){
        // This means we have a list of just one element
        if(r - l + 1 <= 1){
            return pairs;
        }

        int m = (l + r) / 2;
        mergeSortHelper(pairs, l, m);
        mergeSortHelper(pairs, m + 1, r);

        merge(pairs, l, m, r);

        return pairs;
    }

    public void merge(List<Pair> pair, int l, int m, int r){

        // Copy the sorted left and right halves to temp arrays
        List<Pair> L = new ArrayList<>(pair.subList(l, m + 1));
        List<Pair> R = new ArrayList<>(pair.subList(m + 1, r + 1));

        // Sort
        int i = 0;
        int j = 0;
        int k = l; // for original array
        while(i < L.size() && j < R.size()){
            if(L.get(i).key <= R.get(j).key){
                pair.set(k, L.get(i));
                i++;
            }else{
                pair.set(k, R.get(j));
                j++;
            }
            k++;
        }

        // If there are elements left in either of the arrays
        while(i < L.size()){
            pair.set(k, L.get(i));
            k++;
            i++;
        }

        while(j < R.size()){
            pair.set(k, R.get(j));
            k++;
            j++;
        }

    }
}
