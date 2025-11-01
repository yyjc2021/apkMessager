package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Bko */
/* loaded from: classes6.dex */
public final class C24749Bko extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public FbUserSession A04;
    public C89744Gn A05;
    public C29X A06;
    public C70F A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A16(C01903.attachments_emoji_selector);
        AbstractC165617oR.A1L(c2ggA05, new C22393Akt(13, c479229a, this));
        boolean z = this.A07.A06;
        c2ggA05.A2P(z ? this.A01 : this.A03);
        c2ggA05.A17(2132023000);
        c2ggA05.A2S(z ? this.A00 : this.A02);
        AbstractC49322Fi.A00(c2ggA05, this.A06);
        return AbstractC22352AkD.A0V(AbstractC165617oR.A0C(c2ggA05), null, c03rArrA1R);
    }
}
