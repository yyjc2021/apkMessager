package p000X;

import android.content.Context;
import android.text.format.DateUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: X.Cwf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27523Cwf {
    public final C273418w A00;
    public final C273418w A01;
    public final SimpleDateFormat A02;

    public C27523Cwf() {
        C273418w c273418wA00 = C273518x.A00(16469);
        this.A01 = c273418wA00;
        this.A00 = AbstractC93734aB.A0d();
        this.A02 = new SimpleDateFormat("HH:mm", ((C1D3) C273418w.A0D(c273418wA00)).A04());
    }

    public final String A00(Context context, long j) {
        String string;
        String strReplace = this.A02.format(new Date(j)).replace(' ', '\u00a0');
        C24750yX.A0C(strReplace);
        if (DateUtils.isToday(j)) {
            string = C18O.A0f(context, strReplace, 2132017929);
        } else {
            Object[] objArr = new Object[1];
            if (DateUtils.isToday(j - 86400000)) {
                objArr[0] = strReplace;
                string = context.getString(2132017930, objArr);
            } else {
                objArr[0] = DateUtils.formatDateTime(context, j, 98323).replace(' ', '\u00a0');
                string = context.getString(2132017928, objArr);
            }
        }
        C24750yX.A0C(string);
        return string;
    }
}
