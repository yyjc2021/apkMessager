package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.Deprecated;

/* loaded from: classes8.dex */
public abstract class I1C extends AbstractC37931I1b implements L0K {
    public static final JXI A0C = new JXE(C0RG.A00).A00();
    public JWP A00;
    public EnumC40081Izv A01;
    public EnumC39935IxI A02;
    public EnumC39945IxS A03;
    public EnumC39912Iwv A04;
    public JSR A05;
    public C89744Gn A06;
    public CharSequence A07;
    public String A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public I1C(C41681s6 c41681s6) {
        super(c41681s6);
        this.A05 = JSR.A03;
        this.A0A = true;
        this.A04 = EnumC39912Iwv.A03;
        this.A02 = EnumC39935IxI.A03;
        this.A03 = EnumC39945IxS.A02;
        this.A01 = EnumC40081Izv.FILLED;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f6  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C41673JlX c41673JlX;
        int iA01;
        EnumC41571rt enumC41571rt;
        Object obj;
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c40334JAd);
        CallerContext callerContext = c40334JAd.A00;
        if (callerContext == null) {
            callerContext = CallerContext.A08;
            C24750yX.A0D(callerContext);
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        int iA012 = AnonymousClass001.A01(AbstractC36435HSq.A1H(new KXQ(this, c40334JAd, c41797JnkA0d, c03gA0x), "render_text_color_calculation", c03gA0x));
        C03G c03gA0x2 = AbstractC22352AkD.A0x();
        int iA013 = AnonymousClass001.A01(AbstractC36435HSq.A1H(new KXR(this, c40334JAd, c41797JnkA0d, c03gA0x2), "render_icon_color_calculation", c03gA0x2));
        C03G c03gA0x3 = AbstractC22352AkD.A0x();
        AbstractC88894Cm abstractC88894CmACd = this.A05.A00.ACd(c40334JAd);
        c03gA0x3.element = abstractC88894CmACd;
        C03G c03gA0x4 = AbstractC22352AkD.A0x();
        if (abstractC88894CmACd == null) {
            C03G c03gA0x5 = AbstractC22352AkD.A0x();
            c03gA0x3.element = AbstractC36435HSq.A1H(new KYG(this, c41797JnkA0d, c41797JnkA0d, c03gA0x5, iA013), "render_left_add_on", c03gA0x5);
        }
        C03G c03gA0x6 = AbstractC22352AkD.A0x();
        AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) AbstractC36435HSq.A1H(new KXS(this, c41797JnkA0d, c03gA0x6, iA013), "render_secondary_image", c03gA0x6);
        C03G c03gA0x7 = AbstractC22352AkD.A0x();
        C1GB c1gb = (C1GB) AbstractC36435HSq.A1H(new KYH(callerContext, this, c41797JnkA0d, c03gA0x7, iA012), "render_button_text", c03gA0x7);
        Object obj2 = c03gA0x3.element;
        if (c1gb == null) {
            if (obj2 != null) {
            }
            EnumC39945IxS enumC39945IxS = this.A03;
            JSR jsr = this.A05;
            if (this.A0A) {
                int iOrdinal = enumC39945IxS.ordinal();
                if (iOrdinal != 2 && iOrdinal != 5) {
                    enumC41571rt = EnumC41571rt.A0a;
                }
                iA01 = c40334JAd.A00(enumC41571rt);
                float fA01 = c40334JAd.A04.A01(this.A02.sizeAttribute);
                C03G c03gA0x8 = AbstractC22352AkD.A0x();
                Object objA1H = AbstractC36435HSq.A1H(new RunnableC43174KaI(this, c40334JAd, c41797JnkA0d, c41797JnkA0d, abstractC88894Cm, c1gb, c03gA0x8, c03gA0x3, c03gA0x4, fA01, iA01), "render_button_builder", c03gA0x8);
                C24750yX.A0B(objA1H);
                C03G c03gA0x9 = AbstractC22352AkD.A0x();
                return AbstractC36436HSr.A0i(new KYI(this, c40334JAd, c41797JnkA0d, (AbstractC88894Cm) objA1H, c03gA0x9), "render_pressed_state", c03gA0x9);
            }
            if (jsr != null && (((c41673JlX = jsr.A02) != null && enumC39945IxS == EnumC39945IxS.A06) || ((c41673JlX = jsr.A01) != null && enumC39945IxS == EnumC39945IxS.A03))) {
                iA01 = c40334JAd.A01(c41673JlX);
                float fA012 = c40334JAd.A04.A01(this.A02.sizeAttribute);
                C03G c03gA0x82 = AbstractC22352AkD.A0x();
                Object objA1H2 = AbstractC36435HSq.A1H(new RunnableC43174KaI(this, c40334JAd, c41797JnkA0d, c41797JnkA0d, abstractC88894Cm, c1gb, c03gA0x82, c03gA0x3, c03gA0x4, fA012, iA01), "render_button_builder", c03gA0x82);
                C24750yX.A0B(objA1H2);
                C03G c03gA0x92 = AbstractC22352AkD.A0x();
                return AbstractC36436HSr.A0i(new KYI(this, c40334JAd, c41797JnkA0d, (AbstractC88894Cm) objA1H2, c03gA0x92), "render_pressed_state", c03gA0x92);
            }
            enumC41571rt = enumC39945IxS.backgroundColor;
            iA01 = c40334JAd.A00(enumC41571rt);
            float fA0122 = c40334JAd.A04.A01(this.A02.sizeAttribute);
            C03G c03gA0x822 = AbstractC22352AkD.A0x();
            Object objA1H22 = AbstractC36435HSq.A1H(new RunnableC43174KaI(this, c40334JAd, c41797JnkA0d, c41797JnkA0d, abstractC88894Cm, c1gb, c03gA0x822, c03gA0x3, c03gA0x4, fA0122, iA01), "render_button_builder", c03gA0x822);
            C24750yX.A0B(objA1H22);
            C03G c03gA0x922 = AbstractC22352AkD.A0x();
            return AbstractC36436HSr.A0i(new KYI(this, c40334JAd, c41797JnkA0d, (AbstractC88894Cm) objA1H22, c03gA0x922), "render_pressed_state", c03gA0x922);
        }
        if (obj2 != null) {
            ((AbstractC88894Cm) obj2).A0t(6.0f);
        }
        if (abstractC88894Cm != null) {
            abstractC88894Cm.A0w(6.0f);
        }
        if (c1gb != null && (obj = c03gA0x4.element) != null) {
            ((AbstractC88894Cm) obj).A0w(4.0f);
        }
        EnumC39945IxS enumC39945IxS2 = this.A03;
        JSR jsr2 = this.A05;
        if (this.A0A) {
        }
        enumC41571rt = enumC39945IxS2.backgroundColor;
        iA01 = c40334JAd.A00(enumC41571rt);
        float fA01222 = c40334JAd.A04.A01(this.A02.sizeAttribute);
        C03G c03gA0x8222 = AbstractC22352AkD.A0x();
        Object objA1H222 = AbstractC36435HSq.A1H(new RunnableC43174KaI(this, c40334JAd, c41797JnkA0d, c41797JnkA0d, abstractC88894Cm, c1gb, c03gA0x8222, c03gA0x3, c03gA0x4, fA01222, iA01), "render_button_builder", c03gA0x8222);
        C24750yX.A0B(objA1H222);
        C03G c03gA0x9222 = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0i(new KYI(this, c40334JAd, c41797JnkA0d, (AbstractC88894Cm) objA1H222, c03gA0x9222), "render_pressed_state", c03gA0x9222);
    }

    @Override // p000X.AbstractC37931I1b
    public void A0k(CharSequence charSequence) {
        this.A07 = charSequence;
    }

    public final void A0q(int i) {
        this.A08 = super.A05.A0C(i);
        this.A09 = true;
    }

    public final void A0r(SY2 sy2) {
        this.A00 = A0Q(sy2);
    }

    @Deprecated(message = "")
    public void A0s(AnonymousClass277 anonymousClass277) {
        AbstractC42040JuP.A0J(this, super.A05, anonymousClass277, 16.0f);
    }

    public final void A0t(String str) {
        this.A08 = str;
        this.A09 = false;
    }

    @Override // p000X.L0K
    public EnumC39945IxS BGW() {
        return this.A03;
    }

    @Override // p000X.L0K
    public EnumC39912Iwv BOi() {
        return this.A04;
    }
}
