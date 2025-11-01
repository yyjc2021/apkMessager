package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IMV extends C1H4 {
    public AnonymousClass473 A00;
    public InterfaceC44640Kzz A01;
    public C41780JnQ A02;
    public C159977eg A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A03, zA1b ? 1 : 0, AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0Z)), C0RG.A02, 1, AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A0a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C159977eg c159977eg = this.A03;
        C42864KOm c42864KOm = c159977eg.A01;
        Integer num = c159977eg.A03;
        InterfaceC44640Kzz interfaceC44640Kzz = this.A01;
        AnonymousClass473 anonymousClass473 = this.A00;
        AbstractC165637oT.A11(1, c42864KOm, num, anonymousClass473);
        C38572IQo c38572IQo = new C38572IQo();
        c38572IQo.A02 = c42864KOm;
        c38572IQo.A03 = num;
        c38572IQo.A01 = interfaceC44640Kzz;
        c38572IQo.A00 = anonymousClass473;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c38572IQo);
        C40937JYr c40937JYr = c159977eg.A00.A00;
        String str = c40937JYr.A00;
        List list = c40937JYr.A01;
        C41780JnQ c41780JnQ = this.A02;
        EnumC40028Iys enumC40028Iys = c41780JnQ.A02;
        boolean z = c41780JnQ.A07;
        boolean z2 = c41780JnQ.A0A;
        AbstractC22360AkL.A1N(str, anonymousClass473);
        IR3 ir3 = new IR3();
        ir3.A06 = str;
        ir3.A07 = list;
        ir3.A03 = c41780JnQ;
        ir3.A00 = anonymousClass473;
        ir3.A02 = interfaceC44640Kzz;
        ir3.A01 = null;
        ir3.A04 = enumC40028Iys;
        ir3.A08 = z;
        ir3.A09 = z2;
        ir3.A05 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(ir3, c41681s6, c2h4A0V, c29xA00);
    }
}
