package p000X;

/* renamed from: X.I0u */
/* loaded from: classes8.dex */
public final class C37924I0u extends AbstractC37931I1b {
    public JWP A00;
    public EnumC40081Izv A01;
    public InterfaceC44089Kqu A02;
    public EnumC39928IxB A03;
    public C40710JPd A04;
    public C89744Gn A05;
    public CharSequence A06;
    public CharSequence A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:102:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x007a  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        AbstractC88894Cm abstractC88894CmACd;
        C1GB c1gbA2N;
        AbstractC37926I0w abstractC37926I0wA0q;
        C24750yX.A0G(c40334JAd, 0);
        JWP jwp = this.A00;
        if (jwp == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EnumC39928IxB enumC39928IxB = this.A03;
        if (enumC39928IxB == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC44089Kqu interfaceC44089Kqu = this.A02;
        if (interfaceC44089Kqu == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s6 = super.A04;
        I1P i1pA00 = AbstractC40394JCl.A00(c41681s6);
        ((AbstractC37923I0t) i1pA00).A01 = jwp;
        i1pA00.A0r(this.A01);
        EnumC40079Izt enumC40079Izt = enumC39928IxB.iconSize;
        C24750yX.A0G(enumC40079Izt, 0);
        ((AbstractC37923I0t) i1pA00).A02 = enumC40079Izt;
        ((AbstractC37923I0t) i1pA00).A00 = enumC39928IxB.containerSizeDip;
        EnumC40082Izw enumC40082Izw = (EnumC40082Izw) interfaceC44089Kqu;
        ((AbstractC37923I0t) i1pA00).A04 = new C41673JlX(this.A08 ? enumC40082Izw.iconColor : EnumC41571rt.A0c);
        ((AbstractC37923I0t) i1pA00).A03 = new C41673JlX(this.A08 ? enumC40082Izw.containerColor : EnumC41571rt.A0a);
        i1pA00.A0n("FDSContainedIconButton");
        AbstractC88894Cm abstractC88894CmACd2 = i1pA00.ACd(c40334JAd);
        C40710JPd c40710JPd = this.A04;
        EnumC39850Ivv enumC39850Ivv = c40710JPd != null ? (EnumC39850Ivv) c40710JPd.A01 : null;
        AbstractC88894Cm abstractC88894Cm = abstractC88894CmACd2;
        if (abstractC88894CmACd2 == null) {
            abstractC88894Cm = null;
        }
        if (this.A07 == null) {
            if (abstractC88894Cm != null) {
            }
            I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
            if (abstractC88894Cm == null) {
                abstractC88894Cm.A2M(this.A08);
                c1gbA2N = abstractC88894Cm.A2N();
            } else {
                c1gbA2N = null;
            }
            abstractC37926I0wA0q = i1nA00.A0q(c1gbA2N);
            abstractC37926I0wA0q.A06 = this.A08 ? this.A05 : null;
            abstractC37926I0wA0q.A08 = this.A06;
            AbstractC42040JuP.A0M(abstractC37926I0wA0q);
            C37911I0e c37911I0eA03 = AbstractC41931Jrw.A03(c41681s6);
            c37911I0eA03.A02 = EnumC39736Iu5.A02;
            abstractC37926I0wA0q.A0s(c37911I0eA03);
            if (this.A07 != null && abstractC88894CmACd2 != null) {
                abstractC37926I0wA0q.A03 = abstractC88894CmACd2;
            }
            abstractC37926I0wA0q.A09 = "android.widget.Button";
            return abstractC37926I0wA0q.A0r();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2U();
        c26uA01.A2O(abstractC88894Cm);
        abstractC88894Cm = c26uA01;
        if (this.A07 == null) {
            abstractC88894CmACd = null;
        } else {
            I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
            CharSequence charSequence = this.A07;
            if (charSequence == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            i14A08.A06 = charSequence;
            C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, enumC39850Ivv != null ? AbstractC41982JtD.A03(enumC39850Ivv) : this.A03 == EnumC39928IxB.A05 ? EnumC40022Iym.A07 : EnumC40022Iym.A09);
            c41921JrmA09.A0C = C0RG.A0C;
            c41921JrmA09.A0B = C0RG.A01;
            c41921JrmA09.A03();
            c41921JrmA09.A06(this.A08 ? enumC40082Izw.labelColor : EnumC41571rt.A0e);
            c41921JrmA09.A01 = 2;
            AbstractC42040JuP.A0O(i14A08, c41921JrmA09);
            i14A08.A0s(AnonymousClass277.TOP, this.A03 == EnumC39928IxB.A05 ? 8 : 10);
            abstractC88894CmACd = i14A08.ACd(c40334JAd);
        }
        c26uA01.A2O(abstractC88894CmACd);
        int i = enumC39928IxB.containerSizeDip;
        if (i < 44) {
            abstractC88894Cm.A1x(AnonymousClass277.ALL, AbstractC36436HSr.A00(44.0f, i));
        }
        I1N i1nA002 = AbstractC40391JCi.A00(c41681s6);
        if (abstractC88894Cm == null) {
        }
        abstractC37926I0wA0q = i1nA002.A0q(c1gbA2N);
        abstractC37926I0wA0q.A06 = this.A08 ? this.A05 : null;
        abstractC37926I0wA0q.A08 = this.A06;
        AbstractC42040JuP.A0M(abstractC37926I0wA0q);
        C37911I0e c37911I0eA032 = AbstractC41931Jrw.A03(c41681s6);
        c37911I0eA032.A02 = EnumC39736Iu5.A02;
        abstractC37926I0wA0q.A0s(c37911I0eA032);
        if (this.A07 != null) {
            abstractC37926I0wA0q.A03 = abstractC88894CmACd2;
        }
        abstractC37926I0wA0q.A09 = "android.widget.Button";
        return abstractC37926I0wA0q.A0r();
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        this.A06 = charSequence;
    }

    public final void A0q(SY2 sy2) {
        A0P(AbstractC93744aC.A1X(sy2, SY2.ABW), "Invalid icon provided");
        JWP jwpA0Q = A0Q(sy2);
        if (jwpA0Q == null) {
            ((AbstractC42040JuP) this).A00 = true;
            jwpA0Q = null;
        }
        this.A00 = jwpA0Q;
    }
}
