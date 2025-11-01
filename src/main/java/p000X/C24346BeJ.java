package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BeJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24346BeJ extends C1H4 {
    public FbUserSession A00;
    public C31737Erc A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(this.A00, 16670);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C29X c29xA0W = AbstractC22360AkL.A0W(C61682qx.A00(null, C0RG.A06, 0, C18O.A05(enumC45451zD)), C29963E3e.A00(this, 2), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        C2MQ c2mq = new C2MQ();
        C31737Erc c31737Erc = this.A01;
        c2mq.A02(ThreadKey.A05(c31737Erc.A05));
        c2mq.A1s = c31737Erc.A09;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(c31737Erc.A08);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c2mq.A0Q = uriA04;
        Uri uriA042 = null;
        try {
            uriA042 = C0C4.A04(c31737Erc.A0A);
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        c2mq.A0S = uriA042;
        c2mq.A0c = EnumC28011By.A0E;
        C51332Ox c51332OxA0H = c36571hz.A0H(new ThreadSummary(c2mq), EnumC51172Oe.A0T, "inbox_subtab", 0, false, true, false);
        MigColorScheme migColorScheme = this.A02;
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.ROUND_RECT;
        Integer num = C0RG.A01;
        c2h4A0V.A00(new C53312Zh(fbUserSession, AbstractC22360AkL.A0U(AbstractC165637oT.A0M(C61692qy.A01(null, num, "android.view.View", 0), AbstractC165607oQ.A0s(C0RG.A0H, 0, AbstractC22359AkK.A06()), 0, C18O.A05(enumC45451zD)), C0RG.A0C, 1), c53292Zf, enumC53302Zg, EnumC53302Zg.CIRCULAR, migColorScheme, c51332OxA0H, null, null, "SuggestedCommunityThreadComponent"));
        C53122Yn c53122YnA00 = AbstractC53102Yl.A00(num);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2v(true);
        c2heA05.A2q(this.A01.A09);
        C29T c29t = c53122YnA00.A07;
        c2heA05.A2o(c29t);
        C29V c29v = c53122YnA00.A03;
        c2heA05.A2n(c29v);
        MigColorScheme migColorScheme2 = this.A02;
        c2heA05.A2p(migColorScheme2);
        c2heA05.A2g(1);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s63, c2h4A0V2, c2heA05, 0);
        c2heA0e.A2v(true);
        C272118f.A01(163937);
        C31951Xi c31951Xi = (C31951Xi) C272118f.A01(83206);
        String strA0Z = AbstractC10760Rg.A0Z(" \u2022 ", AbstractC480029j.A08(c2h4A0V2, C18N.A1X(C1CO.A0B(this.A00, 0), 36320257796489362L) ? 2132030951 : 2132033893));
        C31737Erc c31737Erc2 = this.A01;
        c2heA0e.A2q(AbstractC33011Fhm.A00(c31737Erc2, strA0Z, AbstractC10760Rg.A0Z(" \u2022 ", AbstractC480029j.A09(c2h4A0V2, Long.valueOf(c31737Erc2.A01), 2132029385)), c31951Xi.A07()));
        c2heA0e.A2o(c29t);
        c2heA0e.A2n(c29v);
        c2heA0e.A2p(migColorScheme2);
        c2heA0e.A2g(1);
        AbstractC165627oS.A1G(c2heA0e.A2N(), c41681s62, c2h4A0V2, c2h4A0V);
        return C2H5.A0k(c41681s6, c2h4A0V, c29xA0W, c28u, c28u, null);
    }
}
