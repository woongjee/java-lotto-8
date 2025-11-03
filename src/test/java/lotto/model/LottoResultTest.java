package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

public class LottoResultTest {

    @Test
    void addRankAndGetCount() {
        LottoResult result = new LottoResult();

        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FOURTH);

        assertThat(result.getCount(Rank.FIFTH)).isEqualTo(2);
        assertThat(result.getCount(Rank.FOURTH)).isEqualTo(1);
        assertThat(result.getCount(Rank.THIRD)).isEqualTo(0);
    }

    @Test
    void addRankNone() {
        LottoResult result = new LottoResult();
        result.addRank(Rank.NONE);

        assertThat(result.getCount(Rank.NONE)).isEqualTo(0);
    }
}
