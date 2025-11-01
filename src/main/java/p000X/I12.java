package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class I12 extends AbstractC37931I1b {
    public C41164JdE A00;
    public L0K A01;
    public L0K A02;
    public Integer A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;

    public I12(C41681s6 c41681s6) {
        super(c41681s6);
        this.A00 = C41164JdE.A00;
        this.A03 = C0RG.A00;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        AbstractC88894Cm abstractC88894CmACd;
        C24750yX.A0G(c40334JAd, 0);
        L0K l0k = this.A02;
        AbstractC88894Cm abstractC88894CmACd2 = null;
        L0K l0k2 = this.A01;
        if (l0k == null) {
            if (l0k2 == null) {
                return null;
            }
            l0k2.Bi8(AnonymousClass277.TOP, this.A07);
            l0k2.Bi8(AnonymousClass277.BOTTOM, this.A04);
            l0k2.Bi8(AnonymousClass277.START, this.A06);
            l0k2.Bi8(AnonymousClass277.END, this.A05);
            return l0k2.ACd(c40334JAd);
        }
        if (l0k2 == null) {
            throw AnonymousClass001.A0O();
        }
        C41731sB c41731sB = super.A05;
        C41681s6 c41681s6 = super.A04;
        int iA01 = c41731sB.A01(AbstractC41930Jrv.A01(EnumC40031Iyv.A0A, c41681s6) / 2.0f);
        L0K l0k3 = this.A01;
        EnumC39912Iwv enumC39912IwvBOi = l0k3 != null ? l0k3.BOi() : null;
        EnumC39912Iwv enumC39912Iwv = EnumC39912Iwv.A03;
        boolean zA1W = C18O.A1W(enumC39912IwvBOi, enumC39912Iwv);
        L0K l0k4 = this.A02;
        int i = (l0k4 == null || l0k4.BOi() != enumC39912Iwv) ? 0 : 1;
        C4KA c4kaA01 = this.A03 == C0RG.A00 ? AbstractC474926y.A01(c41681s6, "FDSButtonGroup") : C26D.A01(c41681s6, "FDSButtonGroup", 0);
        c4kaA01.A1y(AnonymousClass277.TOP, this.A07 - iA01);
        c4kaA01.A1y(AnonymousClass277.BOTTOM, this.A04 - iA01);
        c4kaA01.A1y(AnonymousClass277.START, this.A06 - iA01);
        c4kaA01.A1y(AnonymousClass277.END, this.A05 - iA01);
        c4kaA01.A0K();
        c4kaA01.A0Z(0.0f);
        L0K l0k5 = this.A01;
        if (l0k5 != null) {
            l0k5.Bi8(AnonymousClass277.ALL, iA01);
            l0k5.BkN(zA1W ? 45.0f : 0.0f);
            l0k5.AUx(i ^ 1);
            abstractC88894CmACd = l0k5.ACd(c40334JAd);
        } else {
            abstractC88894CmACd = null;
        }
        c4kaA01.A2O(abstractC88894CmACd);
        L0K l0k6 = this.A02;
        if (l0k6 != null) {
            l0k6.Bi8(AnonymousClass277.ALL, iA01);
            l0k6.BkN(i != 0 ? 45 : 0);
            l0k6.AUx(!zA1W ? 1 : 0);
            abstractC88894CmACd2 = l0k6.ACd(c40334JAd);
        }
        c4kaA01.A2O(abstractC88894CmACd2);
        c4kaA01.A2T((!zA1W || i == 0) ? EnumC25949CKv.NO_WRAP : EnumC25949CKv.WRAP);
        return c4kaA01;
    }

    @Override // p000X.AbstractC37931I1b
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        C24750yX.A0G(anonymousClass277, 0);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.ALL;
        if (anonymousClass277 == anonymousClass2772 || anonymousClass277 == AnonymousClass277.HORIZONTAL || anonymousClass277 == AnonymousClass277.LEFT || anonymousClass277 == AnonymousClass277.START) {
            this.A06 = i;
        }
        if (anonymousClass277 == anonymousClass2772 || anonymousClass277 == AnonymousClass277.HORIZONTAL || anonymousClass277 == AnonymousClass277.RIGHT || anonymousClass277 == AnonymousClass277.END) {
            this.A05 = i;
        }
        if (anonymousClass277 == anonymousClass2772 || anonymousClass277 == AnonymousClass277.VERTICAL || anonymousClass277 == AnonymousClass277.TOP) {
            this.A07 = i;
        }
        if (anonymousClass277 == anonymousClass2772 || anonymousClass277 == AnonymousClass277.VERTICAL || anonymousClass277 == AnonymousClass277.BOTTOM) {
            this.A04 = i;
        }
    }

    public final void A0q(I0R i0r) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = i0r;
    }

    public final void A0r(I0R i0r) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = i0r;
    }
}
