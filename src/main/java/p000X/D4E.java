package p000X;

import android.content.Context;
import android.text.format.DateUtils;
import java.util.Date;

/* loaded from: classes6.dex */
public final class D4E {
    public static final D4E A01 = new D4E();
    public static final C273418w A00 = AbstractC93734aB.A0d();

    public final String A00(Context context, long j) {
        String string;
        int i;
        Object[] objArr;
        int i2;
        C56862gg c56862gg = (C56862gg) C272118f.A01(65554);
        String str = c56862gg.A00().format(new Date(j));
        C24750yX.A0C(str);
        if (DateUtils.isToday(j - 86400000)) {
            i = 2132031125;
            objArr = new Object[2];
            i2 = 2132031129;
        } else {
            if (j <= C273418w.A00(A00) || !DateUtils.isToday(j)) {
                string = context.getString(2132031127);
                C24750yX.A0C(string);
                return string;
            }
            i = 2132031125;
            objArr = new Object[2];
            i2 = 2132031128;
        }
        objArr[0] = context.getString(i2);
        objArr[1] = str;
        string = context.getString(i, objArr);
        C24750yX.A0C(string);
        return string;
    }
}
