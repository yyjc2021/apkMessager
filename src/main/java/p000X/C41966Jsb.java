package p000X;

import android.content.Context;
import android.graphics.Typeface;

/* renamed from: X.Jsb */
/* loaded from: classes8.dex */
public final class C41966Jsb {
    public static Typeface A00(Context context, C41966Jsb c41966Jsb, C41681s6 c41681s6) {
        Typeface typefaceA01 = AbstractC41982JtD.A01(context, c41966Jsb.A03(c41681s6), EnumC40022Iym.A08);
        if (typefaceA01 != null) {
            return typefaceA01;
        }
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        return typeface;
    }

    public static Typeface A01(Context context, C41966Jsb c41966Jsb, C41681s6 c41681s6) {
        Typeface typefaceA01 = AbstractC41982JtD.A01(context, c41966Jsb.A03(c41681s6), EnumC40022Iym.A0J);
        if (typefaceA01 != null) {
            return typefaceA01;
        }
        Typeface typeface = Typeface.DEFAULT_BOLD;
        C24750yX.A0D(typeface);
        return typeface;
    }

    public static C41922Jrn A02(C41681s6 c41681s6) {
        return C41922Jrn.A05.A03(c41681s6);
    }

    public final C41922Jrn A03(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return new C41922Jrn((C40122J1l) c41681s6.A0M(C40122J1l.class), C41829JpK.A00);
    }

    public final C41922Jrn A04(C41681s6 c41681s6) {
        return c41681s6 == null ? new C41922Jrn(null, C41829JpK.A00) : A03(c41681s6);
    }
}
