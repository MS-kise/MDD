package domain.logic;

import domain.data.回答結果;
import domain.data.日付;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class 日程調整 {

    public static Optional<日付> 決定候補日を特定(List<回答結果> 回答結果一覧) {
        if (回答結果一覧 == null || 回答結果一覧.isEmpty()) return Optional.empty();

        List<回答結果> 全員出席日 = 回答結果一覧.stream()
                .filter(回答結果::全員出席)
                .collect(Collectors.toList());

        if (全員出席日.size() == 0) {
            return Optional.empty();
        } else if (全員出席日.size() == 1) {
            return Optional.of(全員出席日.get(0).get日付());
        } else {
            return 再調整.最速全員出席日(全員出席日);
        }
    }
}
