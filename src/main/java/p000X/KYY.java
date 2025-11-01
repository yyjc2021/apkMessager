package p000X;

/* loaded from: classes8.dex */
public final class KYY implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$AbstractBuilder$onBuild$$inlined$traceRender$1";
    public final /* synthetic */ C40334JAd A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I18 A03;
    public final /* synthetic */ C03G A04;

    public KYY(C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I18 i18, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A00 = c40334JAd;
        this.A03 = i18;
        this.A01 = c41797Jnk2;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01ae: IGET (r0 I:X.Jnk) = (r8 I:X.KYY) X.KYY.A02 X.Jnk, block:B:63:0x01ae */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.KYY] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r8;
        float fA01;
        boolean z;
        float f;
        InterfaceC44632Kzr interfaceC44632Kzr;
        C41922Jrn c41922Jrn;
        EnumC40026Iyq enumC40026Iyq;
        try {
            C41797Jnk c41797Jnk = this.A02;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "render_profile_photo_on_build");
            c41797Jnk.A00();
            C03G c03g = this.A04;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            C40334JAd c40334JAd = this.A00;
            c03gA0x.element = c40334JAd;
            I18 i18 = this.A03;
            if (i18.A07 == null) {
                throw AnonymousClass001.A0O();
            }
            J7c j7cA02 = c40334JAd.A02();
            C41673JlX c41673JlX = i18.A06;
            if (c41673JlX != null) {
                j7cA02.A01 = c41673JlX;
            }
            c03gA0x.element = j7cA02.A00();
            C24750yX.A0F(i18.A09);
            C23950we c23950we = new C23950we();
            C41922Jrn c41922Jrn2 = ((C40334JAd) c03gA0x.element).A04;
            int i2 = i18.A02;
            EnumC39909Iws enumC39909Iws = EnumC39909Iws.A0E;
            c23950we.element = c41922Jrn2.A01(i2 >= enumC39909Iws.sizeDip ? EnumC40027Iyr.A0K : EnumC40027Iyr.A0J);
            ((C40334JAd) c03gA0x.element).A04.A01(i18.A02 >= enumC39909Iws.sizeDip ? EnumC40027Iyr.A0K : EnumC40027Iyr.A0J);
            C40334JAd c40334JAd2 = (C40334JAd) c03gA0x.element;
            EnumC39932IxF enumC39932IxF = i18.A07;
            int i3 = i18.A02;
            int iOrdinal = enumC39932IxF.ordinal();
            if (iOrdinal == 0) {
                fA01 = AbstractC36435HSq.A01(i3);
            } else {
                if (iOrdinal != 1) {
                    throw AnonymousClass002.A05(enumC39932IxF, "Unknown style: ", AnonymousClass001.A0k());
                }
                if (i3 <= 40) {
                    c41922Jrn = c40334JAd2.A04;
                    enumC40026Iyq = EnumC40026Iyq.A0Z;
                } else {
                    c41922Jrn = c40334JAd2.A04;
                    enumC40026Iyq = i3 <= 72 ? EnumC40026Iyq.A0Y : EnumC40026Iyq.A0X;
                }
                fA01 = C41989JtK.A00(enumC40026Iyq, c41922Jrn.A01);
            }
            int iA00 = 0;
            int i4 = i18.A02;
            if (i4 < enumC39909Iws.sizeDip) {
                z = true;
                f = i4;
            } else {
                z = false;
                f = i4 - (2.0f * c23950we.element);
            }
            C41797Jnk c41797Jnk2 = this.A01;
            C03G c03gA0x2 = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) AbstractC36435HSq.A1H(new RunnableC43138KZi(c41797Jnk2, c41797Jnk2, i18, c03gA0x2, c03gA0x, fA01, f), "profile_photo_vito_creation", c03gA0x2);
            C41673JlX c41673JlX2 = i18.A06;
            int iA01 = c41673JlX2 != null ? ((C40334JAd) c03gA0x.element).A01(c41673JlX2) : i18.A02 < enumC39909Iws.sizeDip ? 0 : ((C40334JAd) c03gA0x.element).A00(EnumC41571rt.A29);
            C03G c03gA0x3 = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894CmA0i = (AbstractC88894Cm) AbstractC36435HSq.A1H(new RunnableC43139KZj(c41797Jnk2, c41797Jnk2, i18, abstractC88894Cm, c23950we, c03gA0x3, iA01), "profile_photo_ring_addition", c03gA0x3);
            J33 j33 = i18.A08;
            if (j33 != null && (interfaceC44632Kzr = j33.A00) != null) {
                int i5 = i18.A01;
                if (i5 == -1) {
                    i5 = i18.A02;
                }
                boolean zA1X = C18N.A1X(C1CO.A03(), 72342135622148390L);
                C03G c03gA0x4 = AbstractC22352AkD.A0x();
                abstractC88894CmA0i = AbstractC36436HSr.A0i(new RunnableC43153KZx(c41797Jnk2, interfaceC44632Kzr, i18, abstractC88894CmA0i, c03gA0x4, c03gA0x, i5, zA1X), "profile_photo_badge_creation", c03gA0x4);
                iA00 = C0CS.A00(C41681s6.A00(((AbstractC37931I1b) i18).A04), 1.0f);
            } else if (i18.A0B != null) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(((AbstractC37931I1b) i18).A04, "FDSProfilePhotoWithOverlay");
                anonymousClass273A01.A2O(abstractC88894CmA0i);
                anonymousClass273A01.A2P(i18.A0B);
                abstractC88894CmA0i = anonymousClass273A01;
            }
            abstractC88894CmA0i.A28("android.widget.ImageView");
            C03G c03gA0x5 = AbstractC22352AkD.A0x();
            AbstractC88894Cm abstractC88894CmA0i2 = AbstractC36436HSr.A0i(new RunnableC43154KZy(c41797Jnk2, i18, abstractC88894CmA0i, abstractC88894Cm, c03gA0x5, c03gA0x, fA01, z), "profile_photo_pressed_state_setup", c03gA0x5);
            if (abstractC88894CmA0i2 != null) {
                abstractC88894CmA0i2.A1y(AnonymousClass277.END, i18.A00 - iA00);
                AbstractC36438HSt.A1O(abstractC88894CmA0i2);
            } else {
                abstractC88894CmA0i2 = null;
            }
            c03g.element = abstractC88894CmA0i2;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r8.A02);
            throw th;
        }
    }
}
