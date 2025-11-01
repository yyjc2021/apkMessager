package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R1F implements InterfaceC161927hu {
    public C5N0 A00;
    public C5N0 A01;
    public C5N9 A02;
    public String A03;
    public boolean A04;

    @Override // p000X.InterfaceC161927hu
    public InterfaceC163437kS DF3(C111875Me c111875Me, C5MC c5mc, AbstractC50929OhB abstractC50929OhB) {
        R17 r17 = new R17();
        r17.A00 = AbstractC36435HSq.A0T();
        r17.A01 = AbstractC36435HSq.A0W();
        r17.A02 = c5mc;
        r17.A06 = abstractC50929OhB;
        r17.A07 = this.A03;
        r17.A08 = this.A04;
        AbstractC50930OhC abstractC50930OhCA02 = AbstractC50930OhC.A02(this.A00);
        r17.A03 = abstractC50930OhCA02;
        abstractC50929OhB.A0A(abstractC50930OhCA02);
        abstractC50930OhCA02.A0B(r17);
        AbstractC50930OhC abstractC50930OhCA022 = AbstractC50930OhC.A02(this.A01);
        r17.A04 = abstractC50930OhCA022;
        abstractC50929OhB.A0A(abstractC50930OhCA022);
        abstractC50930OhCA022.A0B(r17);
        C127665zt c127665zt = new C127665zt(this.A02);
        r17.A05 = c127665zt;
        c127665zt.A03(abstractC50929OhB);
        c127665zt.A02(r17);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return r17;
    }
}
