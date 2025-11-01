package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.7a7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157487a7 {
    public static final C109485Br A00(C29T c29t, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, String str) {
        C24750yX.A0G(str, 0);
        if (c29t == null) {
            c29t = C29T.A0E;
        }
        int iIntValue = num != null ? num.intValue() : migColorScheme.Amk();
        C109485Br c109485Br = new C109485Br();
        c109485Br.A04 = str;
        c109485Br.A02 = migColorScheme;
        c109485Br.A03 = charSequence;
        c109485Br.A01 = c29t;
        c109485Br.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109485Br;
    }

    public static final C109485Br A01(MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        C24750yX.A0G(migColorScheme, 1);
        String strValueOf = String.valueOf(i);
        C29T c29t = C29T.A0E;
        int iAmk = migColorScheme.Amk();
        C109485Br c109485Br = new C109485Br();
        c109485Br.A04 = strValueOf;
        c109485Br.A02 = migColorScheme;
        c109485Br.A03 = charSequence;
        c109485Br.A01 = c29t;
        c109485Br.A00 = iAmk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109485Br;
    }
}
