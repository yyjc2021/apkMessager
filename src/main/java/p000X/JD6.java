package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes8.dex */
public abstract class JD6 {
    public static final String A00(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0P("can't format negative byte counts");
        }
        int i = 0;
        String[] strArr = {"KiB", "MiB", "GiB", "TiB"};
        double d = j;
        while (true) {
            d /= 1024.0d;
            if (d < 1024.0d || i + 1 >= 4) {
                break;
            }
            i++;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%.01f %s", Double.valueOf(d), strArr[i]);
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }
}
