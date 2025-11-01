package p000X;

/* loaded from: classes8.dex */
public abstract class I17 extends AbstractC37931I1b {
    public JWP A00;
    public EnumC40081Izv A01;
    public EnumC39929IxC A02;
    public JIT A03;
    public EnumC41571rt A04;
    public EnumC39823IvU A05;
    public C89744Gn A06;
    public CharSequence A07;
    public boolean A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public EnumC39898Iwh A0D;

    public I17(C41681s6 c41681s6) {
        super(c41681s6);
        this.A02 = EnumC39929IxC.A08;
        this.A01 = EnumC40081Izv.FILLED;
        EnumC39898Iwh enumC39898Iwh = EnumC39898Iwh.A03;
        this.A04 = enumC39898Iwh.iconColor;
        this.A0D = enumC39898Iwh;
        this.A08 = true;
        this.A03 = JIT.A00;
        this.A05 = EnumC39823IvU.A07;
    }

    public static final AbstractC88894Cm A00(EnumC39929IxC enumC39929IxC, EnumC39898Iwh enumC39898Iwh, AbstractC88894Cm abstractC88894Cm, AbstractC88894Cm abstractC88894Cm2, C41681s6 c41681s6, C89744Gn c89744Gn, CharSequence charSequence) {
        EnumC39897Iwg enumC39897Iwg;
        if (enumC39929IxC != null) {
            float f = enumC39929IxC.pressedStateSize;
            if (f < 44.0f) {
                abstractC88894Cm.A1x(AnonymousClass277.ALL, Math.max(0.0f, AbstractC36436HSr.A00(44.0f, f)));
            }
        }
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        ((AbstractC37926I0w) i1nA00).A04 = abstractC88894Cm;
        i1nA00.A06 = c89744Gn;
        i1nA00.A08 = charSequence;
        C24750yX.A0G(c41681s6, 0);
        switch (enumC39898Iwh.ordinal()) {
            case 0:
            case 1:
            case 6:
                enumC39897Iwg = EnumC39897Iwg.A06;
                break;
            case 2:
            case 3:
                enumC39897Iwg = EnumC39897Iwg.A07;
                break;
            case 4:
            case 5:
                enumC39897Iwg = EnumC39897Iwg.A04;
                break;
            default:
                throw C18N.A16();
        }
        C37911I0e c37911I0e = new C37911I0e(enumC39897Iwg, c41681s6);
        c37911I0e.A02 = EnumC39736Iu5.A02;
        i1nA00.A0s(c37911I0e);
        if (abstractC88894Cm2 != null) {
            ((AbstractC37926I0w) i1nA00).A03 = abstractC88894Cm2;
        }
        i1nA00.A09 = "android.widget.Button";
        return i1nA00.A0r();
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C24750yX.A0G(c40334JAd, 0);
        EnumC39929IxC enumC39929IxC = this.A02;
        EnumC40079Izt enumC40079Izt = enumC39929IxC.iconSize;
        float f = enumC39929IxC.pressedStateSize;
        C41731sB c41731sB = super.A05;
        C24750yX.A0G(enumC40079Izt, 0);
        int iA01 = c41731sB.A01((f - enumC40079Izt.mSizeDp) / 2.0f);
        EnumC41571rt enumC41571rt = this.A04;
        C41681s6 c41681s6 = super.A04;
        I1T i1tA01 = AbstractC41831JpM.A01(c41681s6);
        JWP jwp = this.A00;
        if (jwp == null) {
            throw AnonymousClass001.A0O();
        }
        ((I13) i1tA01).A01 = jwp;
        EnumC40081Izv enumC40081Izv = this.A01;
        if (enumC40081Izv == null) {
            enumC40081Izv = EnumC40081Izv.FILLED;
        }
        ((I13) i1tA01).A03 = enumC40081Izv;
        ((I13) i1tA01).A02 = enumC40079Izt;
        if (!this.A08) {
            enumC41571rt = EnumC41571rt.A0c;
        }
        i1tA01.A0v(enumC41571rt);
        EnumC39823IvU enumC39823IvU = this.A05;
        C24750yX.A0G(enumC39823IvU, 0);
        ((I13) i1tA01).A05 = enumC39823IvU;
        i1tA01.A0Z(f);
        i1tA01.A0X(f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        i1tA01.A0h(anonymousClass277, this.A0C - iA01);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        i1tA01.A0h(anonymousClass2772, this.A09 - iA01);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
        i1tA01.A0h(anonymousClass2773, this.A0B - iA01);
        AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
        i1tA01.A0h(anonymousClass2774, this.A0A - iA01);
        AbstractC88894Cm abstractC88894CmACd = i1tA01.ACd(c40334JAd);
        if (this.A02 == EnumC39929IxC.A07) {
            if (abstractC88894CmACd != null) {
                int iA012 = c41731sB.A01((44.0f - enumC40079Izt.mSizeDp) / 2.0f);
                C28u c28u = C28u.CENTER;
                abstractC88894CmACd.A1o(c28u);
                abstractC88894CmACd.A2M(this.A08);
                abstractC88894CmACd.A1x(AnonymousClass277.VERTICAL, 4.5f);
                EnumC39898Iwh enumC39898Iwh = this.A0D;
                C89744Gn c89744Gn = this.A08 ? this.A06 : null;
                CharSequence charSequence = this.A07;
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2V();
                anonymousClass273A01.A2Q(c28u);
                anonymousClass273A01.A0p(44.0f);
                anonymousClass273A01.A0a(44.0f);
                anonymousClass273A01.A2O(A00(null, enumC39898Iwh, abstractC88894CmACd, anonymousClass273A01, c41681s6, c89744Gn, charSequence));
                anonymousClass273A01.A1y(anonymousClass277, this.A0C - iA012);
                anonymousClass273A01.A1y(anonymousClass2772, this.A09 - iA012);
                anonymousClass273A01.A1y(anonymousClass2773, this.A0B - iA012);
                anonymousClass273A01.A1y(anonymousClass2774, this.A0A - iA012);
                return anonymousClass273A01;
            }
        } else if (abstractC88894CmACd != null) {
            abstractC88894CmACd.A2M(this.A08);
            return A00(this.A02, this.A0D, abstractC88894CmACd, null, c41681s6, this.A08 ? this.A06 : null, this.A07);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC37931I1b
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        switch (AbstractC22359AkK.A03(anonymousClass277)) {
            case 1:
                this.A0C = i;
                break;
            case 2:
            default:
                super.A0h(anonymousClass277, i);
                break;
            case 3:
                this.A09 = i;
                break;
            case 4:
                this.A0B = i;
                break;
            case 5:
                this.A0A = i;
                break;
            case 6:
                this.A0B = i;
                this.A0A = i;
                break;
            case 7:
                this.A0C = i;
                this.A09 = i;
                break;
            case 8:
                this.A0C = i;
                this.A09 = i;
                this.A0B = i;
                this.A0A = i;
                break;
        }
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        this.A07 = charSequence;
    }

    public final void A0q(SY2 sy2) {
        this.A00 = AbstractC42040JuP.A03(sy2, this);
    }

    public final void A0r(EnumC39898Iwh enumC39898Iwh) {
        C24750yX.A0G(enumC39898Iwh, 0);
        this.A04 = enumC39898Iwh.iconColor;
        this.A0D = enumC39898Iwh;
    }
}
