package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.ALz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21419ALz implements C68G {
    public static final C21419ALz A00 = new C21419ALz();
    public static final InterfaceC21907AcR A01 = AMA.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String str;
        C24750yX.A0G(c6d4, 6);
        String str2 = c6d4.A0P;
        if (str2 == null || (str = c6d4.A0O) == null) {
            return null;
        }
        String str3 = c6d4.A0N;
        String str4 = c6d4.A0Q;
        Long l = c6d4.A0B;
        C9II c9ii = new C9II();
        c9ii.A03 = str2;
        c9ii.A01 = str3;
        c9ii.A04 = str4;
        c9ii.A00 = l;
        c9ii.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ii;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
