package lotto.model;

import java.util.HashSet;
import java.util.List;

public class LottoValidator {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    public static void validateLottoNumbers(List<Integer> numbers){
        validateDuplicate(numbers);
        validateRange(numbers);
    }

    private static void validateDuplicate(List<Integer> numbers) {
        if(numbers.size() != new HashSet<>(numbers).size()){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    private static void validateRange(List<Integer> numbers) {
        for(int number : numbers){
            if(number < MIN_NUMBER || number > MAX_NUMBER){
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }
    }

    public static List<Integer> sortNumbers(List<Integer> numbers) {
        return numbers.stream().sorted().toList();
    }
}
