// 使い方例（動作イメージ）
import domain.data.*;
import domain.logic.日程調整;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        名前 a = new 名前("山田太郎");
        名前 b = new 名前("佐藤花子");
        名前 c = new 名前("鈴木一郎");

        回答結果 d1 = new 回答結果(
                new 日付(new Date(2025 - 1900, Calendar.OCTOBER, 10)), // 2025-10-10
                List.of(
                        new 個人結果(a, 出欠可否.出席),
                        new 個人結果(b, 出欠可否.出席),
                        new 個人結果(c, 出欠可否.出席)
                )
        );

        回答結果 d2 = new 回答結果(
                new 日付(new Date(2025 - 1900, Calendar.OCTOBER, 11)), // 2025-10-11
                List.of(
                        new 個人結果(a, 出欠可否.調整次第),
                        new 個人結果(b, 出欠可否.出席),
                        new 個人結果(c, 出欠可否.未定)
                )
        );

        回答結果 d3 = new 回答結果(
                new 日付(new Date(2025 - 1900, Calendar.OCTOBER, 12)), // 2025-10-12
                List.of(
                        new 個人結果(a, 出欠可否.出席),
                        new 個人結果(b, 出欠可否.出席),
                        new 個人結果(c, 出欠可否.欠席)
                )
        );

        List<回答結果> 一覧 = List.of(d1, d2, d3);

        var 決定 = 日程調整.決定候補日を特定(一覧);
        if (決定.isPresent()) {
            System.out.println("✅ 日程確定: " + 決定.get());
        } else {
            System.out.println("🔁 再調整が必要です");
        }
    }
}
