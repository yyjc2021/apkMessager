package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.ChatTemplate;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BeD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24340BeD extends C1H4 {
    public FbUserSession A00;
    public ChatTemplate A01;
    public C26793Cje A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA0T = AbstractC22352AkD.A0T(c479229a, C29673DwS.A00(this, 40));
        boolean z = this.A01.A04;
        C29971E3m c29971E3m = new C29971E3m(44, c2jgA0T, this);
        Integer num = C0RG.A1G;
        if (!z) {
            c29971E3m = null;
        }
        C29X c29xA0T = AbstractC165637oT.A0T(null, num, c29971E3m);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        MigColorScheme migColorScheme = this.A03;
        C57392hg c57392hgA05 = C56852gf.A05(c41681s62);
        c57392hgA05.A2Q(AbstractC53282Ze.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c57392hgA05, enumC45451zD);
        AbstractC165617oR.A1F(c57392hgA05, enumC45451zD);
        c57392hgA05.A2R(migColorScheme);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A01.A03);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c57392hgA05.A2P(uriA04);
        c2h4A0V.A00(c57392hgA05.A2N());
        C29X c29xA0F = AbstractC22362AkN.A0F(null);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        AbstractC22358AkJ.A1Q(c2heA05, this.A01.A02);
        AbstractC22358AkJ.A1H(c2h4A0V2, this.A03, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s63, 0);
        AbstractC165627oS.A1O(c2heA052, this.A01.A01);
        c2heA052.A2p(this.A03);
        AbstractC93744aC.A1E(c2heA052, EnumC45451zD.A07);
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA0F, c2heA052);
        return AbstractC22354AkF.A0b(new C25064Bpt(fbUserSession, z ? AbstractC165607oQ.A0b(new C29971E3m(43, c2jgA0T, this)) : null, null, AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(enumC45451zD), 0), this.A03, AbstractC165627oS.A1Y(c2jgA0T), z), c41681s6, c2h4A0V, c29xA0T);
    }
}
