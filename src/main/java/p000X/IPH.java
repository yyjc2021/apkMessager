package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* loaded from: classes8.dex */
public final class IPH extends C1H4 {
    public static final PlayerOrigin A04 = PlayerOrigin.A0L;
    public float A00;
    public int A01;
    public C6J9 A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
        C37258Hlz c37258Hlz = new C37258Hlz(this, 0);
        C6J9 c6j9 = this.A02;
        String strA03 = c6j9.A03();
        PlayerOrigin playerOrigin = A04;
        C167327sI c167327sIA04 = c131276FwA0z.A07(playerOrigin, strA03).A04();
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43988Kof(c167327sIA04, C18N.A08(C1CO.A03(), 72623370080093550L), this, C18N.A08(C1CO.A03(), 72623370080159087L), 3));
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        c88zA05.A2Q(fbUserSession);
        c88zA05.A1k(c49332FjA0b);
        c88zA05.A2T(new C39094IgR());
        c88zA05.A15(this.A01);
        c88zA05.A2S(playerOrigin);
        c88zA05.A2W(true);
        c88zA05.A2W(true);
        c88zA05.A2V(true);
        c88zA05.A2R(C6I3.A09);
        c88zA05.A2U(c6j9);
        c88zA05.A2P((float) c6j9.A00);
        c88zA05.A01.A0V = false;
        c88zA05.A1T(c37258Hlz);
        c88zA05.A2G(true);
        return c88zA05.A2N();
    }
}
