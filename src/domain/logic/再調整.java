package domain.logic;

import domain.data.回答結果;
import domain.data.日付;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class 再調整 {

    /** 全員出席の候補日の中で最速のものを提案する（なければ empty） */
    public static Optional<日付> 最速全員出席日(List<回答結果> 全員出席日) {
        if (全員出席日 == null || 全員出席日.isEmpty()) return Optional.empty();

        return 全員出席日.stream()// 全員が出席の候補日に絞る
                .map(回答結果::get日付)           // 日付だけ取り出す
                .min(Comparator.naturalOrder());  // Comparable<日付> に基づき最小（最速）を取る
    }
}
