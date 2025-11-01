package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IKI extends C1H4 {
    public AbstractC37459Hr4 A00;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        IOH ioh;
        float f;
        String str;
        boolean z;
        AnonymousClass473 anonymousClass473;
        int i;
        IOH ioh2;
        C24750yX.A0G(c479229a, 0);
        AbstractC37459Hr4 abstractC37459Hr4 = this.A00;
        C41764Jn9 c41764Jn9 = (C41764Jn9) AbstractC51082Nu.A00(c479229a, abstractC37459Hr4 instanceof C39573IrP ? ((C39573IrP) abstractC37459Hr4).A07 : ((C39574IrQ) abstractC37459Hr4).A06);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22362AkN.A0I(AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0f(C0RG.A00, 0)), 16.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str2 = c41764Jn9.A05;
        if (str2 != null && str2.length() > 0) {
            c2h4A0V.A00(new IQY(null, C61682qx.A00(null, C0RG.A03, 0, AbstractC165617oR.A03()), EnumC65342xb.LEFT, null, EnumC40033Iyx.A2Q, EnumC40028Iys.A0V, C39687ItF.A00, str2, null, null, null, 0, 0, false));
        }
        InterfaceC44186KsU interfaceC44186KsU = c41764Jn9.A02;
        if (interfaceC44186KsU instanceof KOG) {
            f = c41764Jn9.A01;
            str = ((KOG) interfaceC44186KsU).A00;
            z = true;
            anonymousClass473 = abstractC37459Hr4.A00;
            i = 50;
        } else {
            if (!(interfaceC44186KsU instanceof KOH)) {
                if (interfaceC44186KsU instanceof KOI) {
                    float f2 = c41764Jn9.A01;
                    C38568IQj c38568IQj = new C38568IQj();
                    c38568IQj.A00 = f2;
                    ioh = c38568IQj;
                } else {
                    if (!(interfaceC44186KsU instanceof KOJ)) {
                        throw C18N.A16();
                    }
                    float f3 = c41764Jn9.A01;
                    IOH ioh3 = new IOH();
                    ioh3.A00 = f3;
                    ioh = ioh3;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ioh2 = ioh;
                return AbstractC165607oQ.A0Y(ioh2, c41681s6, c2h4A0V, c29xA0I);
            }
            f = c41764Jn9.A01;
            str = ((KOH) interfaceC44186KsU).A00;
            z = false;
            anonymousClass473 = abstractC37459Hr4.A00;
            i = 51;
        }
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(abstractC37459Hr4, i);
        C40921JYa c40921JYa = c41764Jn9.A03;
        C24750yX.A0G(anonymousClass473, 4);
        IND ind = new IND();
        ind.A00 = f;
        ind.A03 = str;
        ind.A05 = z;
        ind.A01 = anonymousClass473;
        ind.A04 = c43345KdpA1L;
        ind.A02 = c40921JYa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ioh2 = ind;
        return AbstractC165607oQ.A0Y(ioh2, c41681s6, c2h4A0V, c29xA0I);
    }
}
