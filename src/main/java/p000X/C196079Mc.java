package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9Mc */
/* loaded from: classes5.dex */
public final class C196079Mc extends C1H4 {
    public EnumC168787uq A00;

    public C196079Mc(EnumC168787uq enumC168787uq) {
        C24750yX.A0G(enumC168787uq, 1);
        this.A00 = enumC168787uq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            i = 2132033402;
        } else if (iOrdinal == 2) {
            i = 2132033405;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 2132033406;
        }
        String strA08 = AbstractC480029j.A08(c479229a, i);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C9NZ(null, C29W.A08, strA08, C0RG.A0u, C0RG.A0e, 1, true));
        return C2H5.A01(c41681s6, c2h4A0V);
    }
}
