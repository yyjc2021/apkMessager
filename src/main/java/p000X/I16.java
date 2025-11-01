package p000X;

/* loaded from: classes8.dex */
public abstract class I16 extends AbstractC37931I1b {
    public EnumC39856Iw1 A00;
    public EnumC39857Iw2 A01;
    public EnumC39858Iw3 A02;
    public C89744Gn A03;
    public String A04;
    public String A05;
    public boolean A06;
    public int A07;
    public int A08;
    public JIS A09;

    public I16(C41681s6 c41681s6) {
        super(c41681s6);
        this.A06 = true;
        this.A02 = EnumC39858Iw3.A03;
        this.A01 = EnumC39857Iw2.A02;
        this.A09 = JIS.A00;
    }

    public static final EnumC40022Iym A00(EnumC39791Iuy enumC39791Iuy) {
        int iOrdinal = enumC39791Iuy.ordinal();
        if (iOrdinal == 0) {
            return EnumC40022Iym.A02;
        }
        if (iOrdinal == 1) {
            return EnumC40022Iym.A04;
        }
        if (iOrdinal == 2) {
            return EnumC40022Iym.A06;
        }
        if (iOrdinal == 3) {
            return EnumC40022Iym.A08;
        }
        throw AnonymousClass002.A05(enumC39791Iuy, "Unknown hierarchyLevel: ", AnonymousClass001.A0k());
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        EnumC39791Iuy enumC39791Iuy;
        C24750yX.A0G(c40334JAd, 0);
        C41681s6 c41681s6 = super.A04;
        I1N i1nA00 = AbstractC40391JCi.A00(c41681s6);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, "FDSInternalActionTextButton");
        I14 i14A08 = AbstractC42040JuP.A08(c41681s6, 0);
        String str = this.A05;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        i14A08.A06 = str;
        EnumC39856Iw1 enumC39856Iw1 = this.A00;
        if ((enumC39856Iw1 == null || (enumC39791Iuy = enumC39856Iw1.hierarchyLevel) == null) && (enumC39791Iuy = c40334JAd.A02) == null) {
            enumC39791Iuy = EnumC39791Iuy.A04;
        }
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, A00(enumC39791Iuy));
        c41921JrmA09.A01 = this.A02.maxLines;
        c41921JrmA09.A06(this.A06 ? EnumC41571rt.A0B : EnumC41571rt.A0e);
        c41921JrmA09.A0F = true;
        c41921JrmA09.A07(this.A01.horizontalAlignment);
        AbstractC42040JuP.A0O(i14A08, c41921JrmA09);
        anonymousClass273A01.A2O(i14A08.ACd(c40334JAd));
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A2V();
        anonymousClass273A01.A0W(0.0f);
        anonymousClass273A01.A2M(this.A06);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        anonymousClass273A01.A1t(anonymousClass277, 8.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        anonymousClass273A01.A1t(anonymousClass2772, 10.0f);
        anonymousClass273A01.A1s(anonymousClass2772, -10.0f);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
        int i = this.A08;
        C41731sB c41731sB = super.A05;
        anonymousClass273A01.A1y(anonymousClass2773, i - c41731sB.A01(8.0f));
        anonymousClass273A01.A1y(AnonymousClass277.BOTTOM, this.A07 - c41731sB.A01(8.0f));
        anonymousClass273A01.A1x(anonymousClass277, 4.0f);
        anonymousClass273A01.A1x(anonymousClass2772, 8.0f);
        ((AbstractC37926I0w) i1nA00).A04 = anonymousClass273A01;
        i1nA00.A06 = this.A03;
        String str2 = this.A04;
        if (str2 == null) {
            str2 = this.A05;
        }
        i1nA00.A08 = str2;
        C37911I0e c37911I0eA03 = AbstractC41931Jrw.A03(c41681s6);
        c37911I0eA03.A02 = EnumC39736Iu5.A03;
        c37911I0eA03.A0S(6.0f);
        i1nA00.A0s(c37911I0eA03);
        i1nA00.A09 = "android.widget.Button";
        return i1nA00.A0r();
    }

    @Override // p000X.AbstractC37931I1b
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        int iA03 = AbstractC22359AkK.A03(anonymousClass277);
        if (iA03 == 1) {
            this.A08 = i;
            return;
        }
        if (iA03 != 3) {
            if (iA03 != 7) {
                if (iA03 != 8) {
                    super.A0h(anonymousClass277, i);
                    return;
                }
                this.A08 = i;
                this.A07 = i;
                super.A0h(AnonymousClass277.START, i);
                super.A0h(AnonymousClass277.END, i);
                return;
            }
            this.A08 = i;
        }
        this.A07 = i;
    }

    public final void A0q(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C == null) {
            ((AbstractC42040JuP) this).A00 = true;
            strA0C = null;
        }
        this.A05 = strA0C;
    }

    public final void A0r(String str) {
        this.A04 = str;
    }

    public final void A0s(String str) {
        if (str == null) {
            ((AbstractC42040JuP) this).A00 = true;
            str = null;
        }
        this.A05 = str;
    }
}
