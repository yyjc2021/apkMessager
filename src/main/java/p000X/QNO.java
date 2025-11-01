package p000X;

import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes10.dex */
public final class QNO {
    public final String A00;
    public final String A01;

    public QNO(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
        String str2 = DateFormat.getDateTimeInstance().format(new Date());
        C24750yX.A0C(str2);
        this.A01 = str2;
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A01, ": ", this.A00);
    }
}
