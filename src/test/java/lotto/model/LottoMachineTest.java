package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.Test;

public class LottoMachineTest {
    private final LottoMachine lottoMachine = new LottoMachine();

    @Test
    void issueLottos() {
        List<Lotto> lottos = lottoMachine.issue(5000);
        assertThat(lottos).hasSize(5);
    }
}
