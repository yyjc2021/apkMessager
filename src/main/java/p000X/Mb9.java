package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public abstract class Mb9 {
    @NeverInline
    public static final void A00(C46101LqC c46101LqC, NG9 ng9, String str, String str2) {
        String str3 = str2;
        NOT notA00 = NOT.A00();
        Context context = ng9.A00;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C99424kh c99424kh = ng9.A0D;
        if (str2 == null) {
            str3 = NQJ.A00(c48213Mw2, c99424kh).value;
        }
        notA00.A07(ng9.A01, N4V.A00(context, c46101LqC, c48213Mw2, c99424kh, null, str, str3));
    }
}
