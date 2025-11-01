package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.RhO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55408RhO extends J7D {
    public final String A00;

    public C55408RhO(String str) {
        Integer numValueOf = Integer.valueOf(str.length());
        String strA0Z = AbstractC10760Rg.A0Z("the predefined string ", str);
        super.A00 = numValueOf;
        this.A01 = strA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = str;
    }

    @Override // p000X.J7D
    public InterfaceC44403Kw6 A00(CharSequence charSequence, Object obj, int i, int i2) {
        String strA0u = AbstractC22356AkH.A0u(charSequence, i, i2);
        String str = this.A00;
        if (C24750yX.areEqual(strA0u, str)) {
            return null;
        }
        C24750yX.A0G(str, 1);
        C55064RZd c55064RZd = new C55064RZd();
        c55064RZd.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55064RZd;
    }
}
