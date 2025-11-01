package p000X;

import java.util.Locale;

/* renamed from: X.Pt9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52773Pt9 {
    public int A00;
    public int[] A01;
    public String[] A02;
    public String[] A03;

    public String A00(String str, int i, long j, long j2) {
        Locale locale;
        String str2;
        Object[] objArr;
        Object objValueOf;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i2 = 0;
        while (true) {
            int i3 = this.A00;
            String[] strArr = this.A03;
            if (i2 >= i3) {
                return AnonymousClass001.A0e(strArr[i3], sbA0k);
            }
            sbA0k.append(strArr[i2]);
            int i4 = this.A01[i2];
            if (i4 == 1) {
                sbA0k.append(str);
            } else {
                if (i4 == 2) {
                    locale = Locale.US;
                    str2 = this.A02[i2];
                    objArr = new Object[1];
                    objValueOf = Long.valueOf(j);
                } else if (i4 == 3) {
                    locale = Locale.US;
                    str2 = this.A02[i2];
                    objArr = new Object[1];
                    objValueOf = Integer.valueOf(i);
                } else if (i4 == 4) {
                    locale = Locale.US;
                    str2 = this.A02[i2];
                    objArr = new Object[1];
                    objValueOf = Long.valueOf(j2);
                }
                objArr[0] = objValueOf;
                sbA0k.append(String.format(locale, str2, objArr));
            }
            i2++;
        }
    }
}
