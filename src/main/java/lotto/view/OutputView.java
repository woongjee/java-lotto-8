package lotto.view;

import java.util.List;
import lotto.Lotto;

public class OutputView {
    private static final String LOTTO_COUNT_FORMAT = "%d개를 구매했습니다.";
    private static final String RESULT_HEADER = "당첨 통계\n---";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printLottos(List<Lotto> lottos, int count) {
        System.out.println(String.format(LOTTO_COUNT_FORMAT, count));
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
        System.out.println();
    }
}
