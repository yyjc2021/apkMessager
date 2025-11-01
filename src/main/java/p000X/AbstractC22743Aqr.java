package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Aqr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22743Aqr {
    public static final C109875De A00(CharSequence charSequence) {
        return A01(charSequence, Integer.MAX_VALUE);
    }

    @NeverInline
    public static final C109875De A01(CharSequence charSequence, int i) {
        if (charSequence == null || AbstractC29281Ij.A09(charSequence)) {
            return null;
        }
        return new C109875De(charSequence, i);
    }

    public static void A02(C1083656w c1083656w, CharSequence charSequence) {
        c1083656w.A02 = A00(charSequence);
    }
}
