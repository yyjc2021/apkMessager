package p000X;

import android.content.Context;
import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class JV7 {
    public Context A00;

    public static int A00(JV7 jv7, EnumC41571rt enumC41571rt) {
        return C41601rw.A02.A03(jv7.A00, enumC41571rt);
    }

    public Typeface A01(C41681s6 c41681s6) {
        Typeface typefaceA01 = AbstractC41982JtD.A01(this.A00, C41966Jsb.A02(c41681s6), EnumC40022Iym.A0J);
        if (typefaceA01 != null) {
            return typefaceA01;
        }
        Typeface typeface = Typeface.DEFAULT_BOLD;
        C24750yX.A0D(typeface);
        return typeface;
    }
}
