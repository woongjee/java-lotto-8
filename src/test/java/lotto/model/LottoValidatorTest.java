package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoValidatorTest {

    @Test
    void validateDuplicateNumbers() {
        List<Integer> duplicatedNumbers = List.of(1, 2, 3, 4, 5, 5);
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(duplicatedNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 중복될 수 없습니다.");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 46, 50, -1, 100})
    void validateOutOfRangeNumbers(int invalidNumber) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, invalidNumber);
        assertThatThrownBy(() -> LottoValidator.validateLottoNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    void validateValidNumbers() {
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);
        LottoValidator.validateLottoNumbers(validNumbers);
    }

    @Test
    void sortNumbers() {
        List<Integer> unsortedNumbers = List.of(45, 1, 23, 7, 15, 3);
        List<Integer> sortedNumbers = LottoValidator.sortNumbers(unsortedNumbers);
        assertThat(sortedNumbers).isEqualTo(List.of(1, 3, 7, 15, 23, 45));
    }

}
