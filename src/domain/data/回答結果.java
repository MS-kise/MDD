package domain.data;

import java.util.List;

public class 回答結果 {
    日付 日付;
    List<個人結果> 個人結果リスト;
    public 回答結果(日付 日付, List<個人結果> 個人結果リスト) {
        this.日付 = 日付;
        this.個人結果リスト = 個人結果リスト;
    }

    public 日付 get日付() {
        return 日付;
    }

    public boolean 全員出席() {
        return 個人結果リスト.stream().allMatch(r -> r.get出欠可否() == 出欠可否.出席);
    }
}
