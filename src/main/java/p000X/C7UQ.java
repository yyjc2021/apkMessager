package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7UQ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UQ {
    public static final C109935Dk A00(C29V c29v, C29T c29t, CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        if (charSequence == null || AbstractC18130li.A0Q(charSequence) || charSequence2 == null || charSequence2.length() == 0) {
            return null;
        }
        C109935Dk c109935Dk = new C109935Dk();
        c109935Dk.A04 = charSequence;
        c109935Dk.A03 = charSequence2;
        c109935Dk.A02 = c29t;
        c109935Dk.A01 = c29v;
        c109935Dk.A05 = z;
        c109935Dk.A00 = Math.max(1, i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c109935Dk;
    }
}
