package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.I0x */
/* loaded from: classes8.dex */
public final class C37927I0x extends AbstractC37931I1b {
    public C40157J2w A00;
    public EnumC39863Iw8 A01;
    public C37934I1e A02;
    public C37935I1f A03;
    public C37936I1g A04;
    public Boolean A05;
    public Integer A06;
    public boolean A07;

    public C37927I0x(C41681s6 c41681s6) {
        super(c41681s6);
        C37935I1f c37935I1f = new C37935I1f();
        ((JSV) c37935I1f).A00 = 2;
        c37935I1f.A00 = C0RG.A01;
        this.A03 = c37935I1f;
        C37934I1e c37934I1e = new C37934I1e();
        c37934I1e.A00 = 3;
        this.A02 = c37934I1e;
        C37936I1g c37936I1g = new C37936I1g();
        ((JSV) c37936I1g).A00 = 1;
        this.A04 = c37936I1g;
        this.A01 = EnumC39863Iw8.A02;
        this.A06 = C0RG.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        AbstractC88894Cm abstractC88894CmACd;
        I1A i1a;
        InterfaceC44609KzT interfaceC44609KzT;
        C24750yX.A0G(c40334JAd, 0);
        J7c j7cA02 = c40334JAd.A02();
        j7cA02.A02 = this.A01.hierarchyLevel;
        j7cA02.A01 = new C41673JlX(EnumC41571rt.A29);
        C40334JAd c40334JAdA00 = j7cA02.A00();
        Boolean bool = this.A05;
        EnumC39791Iuy enumC39791Iuy = c40334JAdA00.A02;
        if (enumC39791Iuy == null) {
            enumC39791Iuy = EnumC39791Iuy.A04;
        }
        if (bool == null ? enumC39791Iuy != EnumC39791Iuy.A03 : !bool.booleanValue()) {
            abstractC88894CmACd = null;
        } else {
            C41681s6 c41681s6 = super.A04;
            C24750yX.A0G(c41681s6, 0);
            C37912I0f c37912I0f = new C37912I0f(c41681s6);
            c37912I0f.A0e(AnonymousClass277.HORIZONTAL, AbstractC41930Jrv.A02(EnumC40031Iyv.A0v, c41681s6));
            abstractC88894CmACd = c37912I0f.ACd(c40334JAdA00);
        }
        C41681s6 c41681s62 = super.A04;
        float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1n, c41681s62);
        float fA012 = this.A07 ? 4.0f : AbstractC41930Jrv.A01(EnumC40031Iyv.A1m, c41681s62);
        C37935I1f c37935I1f = this.A03;
        C37934I1e c37934I1e = this.A02;
        C37936I1g c37936I1g = this.A04;
        EnumC39791Iuy enumC39791Iuy2 = c40334JAdA00.A02;
        if (enumC39791Iuy2 == null) {
            enumC39791Iuy2 = EnumC39791Iuy.A04;
        }
        C40878JWg c40878JWg = new C40878JWg();
        c40878JWg.A00 = null;
        C28u c28u = C28u.FLEX_START;
        c40878JWg.A02 = c28u;
        I1A i1aA00 = AbstractC40400JCr.A00(c41681s62);
        i1aA00.A00 = enumC39791Iuy2;
        i1aA00.A0s(new C37938I1i(c37935I1f));
        i1aA00.A02 = c40878JWg;
        i1aA00.A0D = true;
        i1aA00.A0F = false;
        i1aA00.A0r(new C37937I1h(c37934I1e));
        i1aA00.A0t(new C37939I1j(c37936I1g));
        i1aA00.A0e(AnonymousClass277.END, 8.0f);
        C40157J2w c40157J2w = this.A00;
        if (c40157J2w == null || (interfaceC44609KzT = c40157J2w.A01) == null) {
            AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, AnonymousClass277.HORIZONTAL, AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s62));
            AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, AnonymousClass277.TOP, fA01);
            i1a = i1aA00;
            AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, AnonymousClass277.BOTTOM, fA012);
        } else {
            interfaceC44609KzT.AUx(0.0f);
            if (this.A06.intValue() != 1) {
                interfaceC44609KzT.Bj6(c40157J2w.A00);
            } else {
                AbstractC37931I1b.A02(i1aA00).A0f(66.666664f);
            }
            C24750yX.A0G(c41681s62, 0);
            C37918I0o c37918I0o = new C37918I0o(c41681s62);
            c37918I0o.A02 = AbstractC474926y.A01(c41681s62, "FDSBaselineAlignedRow");
            c37918I0o.A03 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37918I0o.A01 = i1aA00;
            c37918I0o.A00 = (int) fA01;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            float fA02 = C41966Jsb.A02(c41681s62).A02(EnumC40031Iyv.A0v);
            C41731sB c41731sB = c37918I0o.A05;
            AbstractC42040JuP.A0J(c37918I0o, c41731sB, anonymousClass277, fA02);
            AbstractC42040JuP.A0J(c37918I0o, c41731sB, AnonymousClass277.BOTTOM, fA012);
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
            AnonymousClass273 anonymousClass273 = c37918I0o.A02;
            anonymousClass273.A2S(enumC49622Gn);
            anonymousClass273.A2R(c28u);
            c37918I0o.A03.add(interfaceC44609KzT);
            i1a = c37918I0o;
        }
        AbstractC88894Cm abstractC88894CmACd2 = i1a.ACd(c40334JAdA00);
        if (abstractC88894CmACd2 == null) {
            return null;
        }
        abstractC88894CmACd2.A1a(null);
        if (abstractC88894CmACd != null) {
            C26u c26uA01 = C26D.A01(c41681s62, "FDSHeader", 0);
            c26uA01.A2O(abstractC88894CmACd);
            c26uA01.A2O(abstractC88894CmACd2);
            abstractC88894CmACd2 = c26uA01;
        }
        abstractC88894CmACd2.A15(c40334JAdA00.A01(c40334JAdA00.A01));
        if (AbstractC879047q.A00(c41681s62.A0C)) {
            abstractC88894CmACd2.A2H(true);
        }
        return abstractC88894CmACd2;
    }
}
