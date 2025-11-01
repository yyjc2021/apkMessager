package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Feo */
/* loaded from: classes7.dex */
public final class C32919Feo {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final C58G A00(FbUserSession fbUserSession, C41681s6 c41681s6, E7F e7f, C31737Erc c31737Erc, MigColorScheme migColorScheme, Function1 function1, int i) {
        C18O.A1M(fbUserSession, 0, e7f);
        C273418w.A0G(this.A04);
        long j = c31737Erc.A05;
        ThreadKey threadKeyA05 = ThreadKey.A05(j);
        C58H c58hA05 = C58G.A05(c41681s6);
        C29X c29xA0Y = null;
        if (function1 != null) {
            C29Y c29y = C29X.A02;
            c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A00, function1);
        }
        AbstractC49322Fi.A00(c58hA05, c29xA0Y);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = j;
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        C36571hz c36571hz = (C36571hz) AbstractC93754aD.A0m(this.A01, fbUserSession, 16670);
        C2MQ c2mq = new C2MQ();
        c2mq.A02(ThreadKey.A05(c31737Erc.A05));
        Integer numValueOf = Integer.valueOf(c31737Erc.A00);
        C35821gg c35821ggA01 = C35811gf.A01(ECF.A12());
        if (numValueOf != null) {
            c35821ggA01.A01(MsysThreadTypeMetadata.A01, new MsysThreadTypeMetadata(numValueOf.intValue()));
        }
        c2mq.A0B(c35821ggA01.A00());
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
        anonymousClass572.A03(c36571hz.A0H(ECF.A0q(c2mq), (!((C182888j7) C273418w.A0D(this.A02)).A00(fbUserSession) || c31737Erc.A04 <= 0) ? EnumC51172Oe.A0T : EnumC51172Oe.A01, C18M.A00(911), 0, false, true, false));
        anonymousClass572.A01(AbstractC53282Ze.A08);
        anonymousClass572.A01 = EnumC53302Zg.ROUND_RECT;
        anonymousClass572.A02(migColorScheme);
        c1083656wA0c.A03 = anonymousClass572.A00();
        c1083656wA0c.A08(c31737Erc.A09);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = new DRH(i, 1, c31737Erc, e7f, threadKeyA05);
        c1083656wA0c.A07(AbstractC33011Fhm.A00(c31737Erc, AbstractC10760Rg.A0Z(" \u2022 ", c41681s6.A0P(2132033893)), AbstractC10760Rg.A0Z(" \u2022 ", AbstractC165617oR.A0u(c41681s6, Long.valueOf(c31737Erc.A01), 2132029385)), ((C31951Xi) C273418w.A0D(this.A03)).A07()));
        AbstractC22354AkF.A1Q(c58hA05, c1083656wA0c);
        return c58hA05.A2N();
    }
}
