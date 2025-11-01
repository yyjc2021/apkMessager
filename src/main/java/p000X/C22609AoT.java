package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.AoT */
/* loaded from: classes6.dex */
public final class C22609AoT extends C1H4 {
    public final C34631eO A00;
    public final Sticker A01;
    public final C4H5 A02;
    public final String A03;
    public final C29X A04;
    public final String A05;

    public C22609AoT(C34631eO c34631eO, C29X c29x, Sticker sticker, C4H5 c4h5, String str, String str2) {
        this.A01 = sticker;
        this.A03 = str;
        this.A05 = str2;
        this.A02 = c4h5;
        this.A04 = c29x;
        this.A00 = c34631eO;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A05;
        String strA09 = str != null ? AbstractC480029j.A09(c479229a, str, 2132023593) : AbstractC480029j.A08(c479229a, 2132023594);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C29X c29x = this.A04;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        c53eA0L.A2P(this.A01.A08);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A0A = new C146106rv();
        AbstractC165617oR.A18(c53eA0L, c53gA0E);
        AbstractC165607oQ.A1M(c53eA0L);
        c53eA0L.A2L(strA09);
        AbstractC165617oR.A1L(c53eA0L, new C22477AmH(49, this, fbUserSessionA0G));
        c53eA0L.A0p(30.0f);
        AbstractC22356AkH.A1B(c53eA0L, c2h4A0V);
        return C2H5.A0B(c41681s6, c2h4A0V, c29x);
    }
}
