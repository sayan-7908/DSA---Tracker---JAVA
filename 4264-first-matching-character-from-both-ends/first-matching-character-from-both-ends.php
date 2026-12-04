class Solution {

    /**
     * @param String $s
     * @return Integer
     */
    function firstMatchingIndex($s) {
        $n = strlen($s);
        for($i = 0; $i <= $n/2;$i++){
            if($s[$i] === $s[$n - $i -1]){
                return $i;
            }
        }
        return -1;
    }
}