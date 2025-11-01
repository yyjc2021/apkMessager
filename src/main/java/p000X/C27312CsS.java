package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.CsS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27312CsS {
    public CharSequence A00;
    public CharSequence A01;
    public Object A02;
    public boolean A03;
    public boolean A04;

    public static C27312CsS A00(CharSequence charSequence, CharSequence charSequence2, Object obj, boolean z) {
        C27312CsS c27312CsS = new C27312CsS();
        c27312CsS.A01 = charSequence;
        c27312CsS.A00 = charSequence2;
        c27312CsS.A02 = obj;
        c27312CsS.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27312CsS;
    }
}
