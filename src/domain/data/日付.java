package domain.data;

import java.util.Date;

public class 日付 {
    Date 日付;

    public 日付(Date 日付){
        this.日付 = 日付;
    }

    public int compareTo(日付 o) {
        return this.日付.compareTo(o.日付);
    }
}
