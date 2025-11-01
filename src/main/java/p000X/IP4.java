package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IP4 extends C1H4 {
    public final EnumC39938IxL A00;
    public final C45441zC A01;
    public final Integer A02;
    public final String A03;

    public IP4(EnumC39938IxL enumC39938IxL, C45441zC c45441zC, Integer num, String str) {
        C24750yX.A0G(num, 3);
        this.A01 = c45441zC;
        this.A03 = str;
        this.A02 = num;
        this.A00 = enumC39938IxL;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C40122J1l c40122J1lA00 = JCX.A00(EnumC84963xC.A0A, C0RG.A00);
        C43993Koo c43993Koo = new C43993Koo(37, this, c479229a);
        IKW ikw = new IKW();
        ikw.A00 = c40122J1lA00;
        ikw.A01 = c43993Koo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC41013Jak.A01(ikw, c479229a.A06, "FDSProgressBar");
    }
}
