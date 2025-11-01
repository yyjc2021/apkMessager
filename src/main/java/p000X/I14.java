package p000X;

import android.graphics.Typeface;

/* loaded from: classes8.dex */
public final class I14 extends AbstractC37931I1b {
    public int A00;
    public int A01;
    public Typeface A02;
    public EnumC39830Ivb A03;
    public EnumC40022Iym A04;
    public C40831JUi A05;
    public CharSequence A06;
    public Float A07;
    public boolean A08;
    public final C41731sB A09;

    public I14(C41681s6 c41681s6) {
        super(c41681s6);
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        this.A09 = c41731sB;
        this.A05 = C40831JUi.A0I;
        this.A08 = true;
        this.A03 = EnumC39830Ivb.A07;
    }

    @Override // p000X.AbstractC37931I1b
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c40334JAd);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36436HSr.A0i(new RunnableC43086KXi(c40334JAd, c41797JnkA0d, this, c03gA0x), "fds_text_build", c03gA0x);
    }

    public I14 A0q(int i) {
        String strA0C = this.A09.A0C(i);
        if (strA0C != null) {
            this.A06 = strA0C;
        }
        return this;
    }

    public final void A0r(C40831JUi c40831JUi) {
        this.A05 = c40831JUi;
    }

    public void A0s(AnonymousClass277 anonymousClass277, float f) {
        C24750yX.A0G(anonymousClass277, 0);
        A0h(anonymousClass277, this.A09.A01(f));
    }

    public void A0t(AnonymousClass277 anonymousClass277, float f) {
        AbstractC42040JuP.A0J(this, super.A05, anonymousClass277, f);
    }

    @Override // p000X.AbstractC37931I1b
    /* renamed from: A0u */
    public void A0h(AnonymousClass277 anonymousClass277, int i) {
        int iA03 = AbstractC22359AkK.A03(anonymousClass277);
        if (iA03 == 1) {
            this.A01 = i;
            return;
        }
        if (iA03 != 3) {
            if (iA03 != 7) {
                if (iA03 != 8) {
                    super.A0h(anonymousClass277, i);
                    return;
                }
                this.A01 = i;
                this.A00 = i;
                super.A0h(AnonymousClass277.START, i);
                super.A0h(AnonymousClass277.END, i);
                return;
            }
            this.A01 = i;
        }
        this.A00 = i;
    }

    public void A0v(AnonymousClass277 anonymousClass277, int i) {
        A0h(anonymousClass277, this.A09.A05(i));
    }
}
