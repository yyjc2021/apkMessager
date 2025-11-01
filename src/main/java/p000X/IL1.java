package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IL1 extends C1H4 {
    public C29X A00;
    public C37451Hqs A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C37451Hqs c37451Hqs = this.A01;
        C41784JnU c41784JnU = (C41784JnU) AbstractC51082Nu.A00(c479229a, c37451Hqs.A0D);
        C36894Hf4 c36894Hf4A00 = JGQ.A00(c479229a);
        C2JI.A00(c479229a, C43752Kka.A00(c36894Hf4A00, c41784JnU, 1), new Object[]{c41784JnU.A07});
        C29X c29x = this.A00;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C44037KpZ c44037KpZ = C44037KpZ.A00;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(c37451Hqs, 37);
        C43345Kdp c43345KdpA1L2 = AbstractC36435HSq.A1L(c37451Hqs, 38);
        C43345Kdp c43345KdpA1L3 = AbstractC36435HSq.A1L(c37451Hqs, 39);
        C43345Kdp c43345KdpA1L4 = AbstractC36435HSq.A1L(c37451Hqs, 40);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A01;
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num, 1);
        C18O.A1M(c44037KpZ, 2, c36894Hf4A00);
        IQ7 iq7 = new IQ7();
        iq7.A02 = c41784JnU;
        iq7.A07 = c44037KpZ;
        iq7.A03 = c43345KdpA1L;
        iq7.A01 = c36894Hf4A00;
        iq7.A05 = c43345KdpA1L2;
        iq7.A04 = c43345KdpA1L3;
        iq7.A06 = c43345KdpA1L4;
        iq7.A00 = c29xA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(iq7);
        Integer num2 = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num2, 100.0f, 0);
        long jA08 = AbstractC22357AkI.A08();
        Integer num3 = C0RG.A0u;
        C29X c29xA002 = C61682qx.A00(c29xA00, num3, 0, jA08);
        long jA06 = AbstractC165617oR.A06();
        Integer num4 = C0RG.A0G;
        C29X c29xA0Y = AbstractC22362AkN.A0Y(c29xA002, AbstractC165607oQ.A0s(num4, 0, jA06), 0, jA06);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        if (c41784JnU.A0E) {
            boolean z = c41784JnU.A0F;
            String str = c41784JnU.A06;
            EnumC22924Atw enumC22924Atw = EnumC22924Atw.A05;
            C42276K1h c42276K1h = new C42276K1h(this, c36894Hf4A00, 3);
            C29X c29xA0T = AbstractC165637oT.A0T(C61682qx.A00(AbstractC165647oU.A0Q(null, num2, num, 100.0f, 0), num4, 0, jA06), C0RG.A02, C43953Ko1.A00);
            EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A16;
            EnumC40029Iyt enumC40029Iyt = EnumC40029Iyt.A1Q;
            if (AbstractC42038JuL.A0E(c2h4A0V2, EnumC40025Iyp.A0h)) {
                num = C0RG.A0C;
            }
            C43752Kka c43752KkaA00 = C43752Kka.A00(c36894Hf4A00, this, 2);
            EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3X;
            EnumC40033Iyx enumC40033Iyx2 = EnumC40033Iyx.A3Y;
            EnumC40024Iyo enumC40024Iyo = EnumC40024Iyo.A0S;
            EnumC40030Iyu enumC40030Iyu = EnumC40030Iyu.A1i;
            c2h4A0V2.A00(new C38566IQh(c42276K1h, c29xA0T, c36894Hf4A00, enumC22924Atw, EnumC40033Iyx.A04, null, null, null, EnumC40024Iyo.A0R, EnumC40029Iyt.A1R, C42760KKh.A0F, C42760KKh.A0G, new C39689ItH(enumC40032Iyw, enumC40033Iyx, enumC40033Iyx2, enumC40024Iyo, EnumC40025Iyp.A0i, enumC40029Iyt, EnumC40029Iyt.A1P, enumC40030Iyu, enumC40030Iyu, num3, num, "Search Images", c43752KkaA00, true), null, str, "", null, null, null, 3, z));
        }
        return AbstractC165607oQ.A0a(C2H5.A0c(c41681s62, c2h4A0V2, c29xA0Y), c41681s6, c2h4A0V, c29x);
    }
}
