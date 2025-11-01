package p000X;

/* loaded from: classes8.dex */
public final class I1F extends AbstractC37931I1b implements InterfaceC44609KzT {
    public int A00;
    public C40601JKs A01;
    public EnumC39860Iw5 A02;
    public EnumC39861Iw6 A03;
    public C40159J2y A04;
    public C40602JKt A05;
    public C41673JlX A06;
    public EnumC39791Iuy A07;
    public C37937I1h A08;
    public C37938I1i A09;
    public C37939I1j A0A;
    public C89744Gn A0B;
    public Integer A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;

    public I1F(C41681s6 c41681s6) {
        super(c41681s6);
        this.A07 = EnumC39791Iuy.A04;
        this.A09 = C37938I1i.A01;
        this.A08 = C37937I1h.A00;
        this.A0A = C37939I1j.A01;
        this.A03 = EnumC39861Iw6.A02;
        this.A02 = EnumC39860Iw5.A03;
        this.A00 = 44;
        this.A0E = true;
        this.A0C = C0RG.A00;
    }

    public static final C26u A00(C1GB c1gb, C41681s6 c41681s6, int i) {
        if (c1gb == null) {
            return null;
        }
        float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A1O, c41681s6);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(c1gb);
        c26uA00.A0F();
        c26uA00.A2V();
        AbstractC36438HSt.A1O(c26uA00);
        c26uA00.A0v(fA01);
        c26uA00.A0g(i - (2.0f * fA01));
        return c26uA00;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        CharSequence charSequence;
        String str;
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c40334JAd);
        J7c j7cA02 = c40334JAd.A02();
        j7cA02.A02 = this.A07;
        j7cA02.A01 = new C41673JlX(EnumC41571rt.A29);
        C40334JAd c40334JAdA00 = j7cA02.A00();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        C0MK c0mk = (C0MK) AbstractC36435HSq.A1H(new KYN(this, c40334JAdA00, c41797JnkA0d, c41797JnkA0d, c03gA0x), "render_text_layout", c03gA0x);
        AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) c0mk.first;
        AbstractC88894Cm abstractC88894Cm2 = (AbstractC88894Cm) c0mk.second;
        AbstractC88894Cm abstractC88894Cm3 = (AbstractC88894Cm) c0mk.third;
        CharSequence charSequence2 = this.A09.A02;
        A0P(((charSequence2 == null || charSequence2.length() == 0) && ((charSequence = this.A08.A02) == null || charSequence.length() == 0)) ? false : true, "At least one of 'mHeadlineText' or 'mBodyText' must be set.");
        C03G c03gA0x2 = AbstractC22352AkD.A0x();
        I1A i1a = (I1A) AbstractC36435HSq.A1H(new RunnableC43134KZe(this, c40334JAdA00, c41797JnkA0d, abstractC88894Cm2, abstractC88894Cm, abstractC88894Cm3, c03gA0x2), "render_text_pairing", c03gA0x2);
        C03G c03gA0x3 = AbstractC22352AkD.A0x();
        Object objA1H = AbstractC36435HSq.A1H(new KZD(this, c40334JAdA00, c41797JnkA0d, c41797JnkA0d, i1a, c03gA0x3), "render_layout", c03gA0x3);
        C24750yX.A0B(objA1H);
        C03G c03gA0x4 = AbstractC22352AkD.A0x();
        AbstractC37926I0w abstractC37926I0w = (AbstractC37926I0w) AbstractC36435HSq.A1H(new KW6(this, c41797JnkA0d, c03gA0x4), "render_pressed_state", c03gA0x4);
        abstractC37926I0w.A04 = (AbstractC88894Cm) objA1H;
        abstractC37926I0w.A06 = this.A0B;
        abstractC37926I0w.A08 = AbstractC49542Gf.A02(this.A09.A02, this.A08.A02, this.A0A.A02);
        if (this.A0B == null) {
            str = null;
        } else {
            str = this.A0D;
            if (str == null) {
                str = "android.widget.Button";
            }
        }
        abstractC37926I0w.A09 = str;
        C37911I0e c37911I0eA03 = AbstractC41931Jrw.A03(super.A04);
        c37911I0eA03.A02 = EnumC39736Iu5.A03;
        abstractC37926I0w.A0s(c37911I0eA03);
        abstractC37926I0w.A07 = null;
        return abstractC37926I0w.A0r();
    }

    public final void A0q(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C != null) {
            this.A08 = new C37937I1h(EnumC39870IwF.A03, strA0C, true);
        }
    }

    public final void A0r(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C != null) {
            C37935I1f c37935I1f = new C37935I1f();
            c37935I1f.A02 = strA0C;
            c37935I1f.A03 = true;
            this.A09 = new C37938I1i(c37935I1f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0s(EnumC39791Iuy enumC39791Iuy) {
        boolean z;
        this.A07 = enumC39791Iuy;
        if (enumC39791Iuy != EnumC39791Iuy.A04) {
            z = enumC39791Iuy == EnumC39791Iuy.A05;
        }
        A0P(z, AnonymousClass001.A0Z(enumC39791Iuy, "FDSListCell only supports Level3 and Level4 FDSHierarchyLevel. Unsupported level: ", AnonymousClass001.A0k()));
    }

    public final void A0t(CharSequence charSequence) {
        if (charSequence != null) {
            this.A08 = new C37937I1h(EnumC39870IwF.A03, charSequence, false);
        }
    }

    public final void A0u(CharSequence charSequence) {
        if (charSequence != null) {
            C37935I1f c37935I1f = new C37935I1f();
            c37935I1f.A02 = charSequence;
            this.A09 = new C37938I1i(c37935I1f);
        }
    }

    public final void A0v(CharSequence charSequence) {
        if (charSequence != null) {
            C37936I1g c37936I1g = new C37936I1g();
            c37936I1g.A02 = charSequence;
            this.A0A = new C37939I1j(c37936I1g);
        }
    }
}
