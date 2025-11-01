package p000X;

import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Nj */
/* loaded from: classes5.dex */
public final class C196409Nj extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C89744Gn A05;
    public C29X A06;
    public C70K A07;
    public boolean A08;

    public C196409Nj(C89744Gn c89744Gn, C29X c29x, C70K c70k, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A07 = c70k;
        this.A01 = i;
        this.A04 = i2;
        this.A08 = z;
        this.A02 = i3;
        this.A00 = i4;
        this.A03 = i5;
        this.A05 = c89744Gn;
        this.A06 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "TRASH_GLYPH_TRANSITION_KEY");
        c51932RwA00.A06(C2IU.A03, C2IU.A08, C2IU.A02);
        AbstractC165607oQ.A1R(c51932RwA00, 500);
        C2S1.A00(c479229a, c51932RwA00);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A16(C01903.attachments_emoji_selector);
        boolean z = this.A08;
        c2ggA05.A2P(z ? this.A02 : this.A07.A05 ? this.A01 : this.A04);
        c2ggA05.A0j(z ? -15.0f : 0.0f);
        c2ggA05.A0k(z ? 1.6f : 1.0f);
        c2ggA05.A17(2132020547);
        AbstractC165617oR.A1L(c2ggA05, new C22477AmH(44, this, c479229a));
        c2ggA05.A2C("TRASH_GLYPH_TRANSITION_KEY");
        c2ggA05.A2S(this.A07.A05 ? this.A00 : this.A03);
        AbstractC49322Fi.A00(c2ggA05, this.A06);
        return new C2YA(AbstractC165617oR.A0C(c2ggA05), null, c03rArrA1R);
    }
}
