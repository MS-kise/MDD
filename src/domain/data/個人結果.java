package domain.data;

public class 個人結果 {
    名前 名前;
    出欠可否 出欠可否;

    public 個人結果(名前 名前, 出欠可否 出欠可否) {
        this.名前 = 名前;
        this.出欠可否 = 出欠可否;
    }

    public 出欠可否 get出欠可否() {
        return 出欠可否;
    }
}
