package p000X;

import android.content.Context;
import android.text.format.DateUtils;
import java.text.DateFormat;

/* renamed from: X.CuM */
/* loaded from: classes6.dex */
public final class C27399CuM {
    public final String A00(Context context, long j, long j2) {
        int i;
        Object[] objArr;
        DateFormat dateTimeInstance;
        String string;
        long jNow = C18P.A0P().now();
        if (j > jNow || jNow >= j2) {
            if (DateUtils.isToday(j)) {
                i = 2132034511;
            } else if (DateUtils.isToday(j - 86400000)) {
                i = 2132034512;
            } else {
                if (jNow >= j) {
                    return "";
                }
                i = 2132034509;
                objArr = new Object[1];
                dateTimeInstance = DateFormat.getDateTimeInstance(2, 3);
                objArr[0] = AbstractC22357AkI.A12(dateTimeInstance, j);
                string = context.getString(i, objArr);
            }
            objArr = new Object[1];
            dateTimeInstance = DateFormat.getTimeInstance(3);
            objArr[0] = AbstractC22357AkI.A12(dateTimeInstance, j);
            string = context.getString(i, objArr);
        } else {
            string = context.getString(2132034510);
        }
        C24750yX.A0C(string);
        return string;
    }
}
