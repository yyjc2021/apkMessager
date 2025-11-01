package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class D8b {
    public Context A00;
    public THD A01;
    public FbUserSession A02;
    public C23J A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public boolean A0C;

    public static final C22I A00(C23229AzN c23229AzN, D8b d8b) {
        C22I c22iA00 = C22I.A00();
        String str = c23229AzN.A01;
        if (str != null) {
            DMR dmrA0T = AbstractC22356AkH.A0T(d8b.A09);
            AbstractC93744aC.A0O(dmrA0T.A03).flowAnnotate(dmrA0T.A02, "SHARED_RC_SOURCE", str);
        }
        A02(d8b, "RESTORE_BACKUP_BLOCK_STORE_RETRIEVE_RC_SUCCESS");
        AbstractC22357AkI.A0G(d8b.A08).A01(d8b.A03, CLF.A04);
        A02(d8b, "RESTORE_BACKUP_BLOCK_STORE_API_START");
        AbstractC22358AkJ.A0M(d8b.A07).A0E(CLS.A04, c23229AzN.A00, AbstractC22361AkM.A0s(d8b.A0B), null, null).A04(new C27984DHg(1, c22iA00, c23229AzN, d8b));
        return c22iA00;
    }

    public static final void A01(D8b d8b, String str) {
        boolean z = d8b.A0C;
        DMR dmrA0T = AbstractC22356AkH.A0T(d8b.A09);
        FbUserSession fbUserSession = d8b.A02;
        if (z) {
            dmrA0T.A05(C0RG.A01);
            AbstractC22356AkH.A0T(d8b.A09).A02(fbUserSession, str);
        } else {
            dmrA0T.A08(str);
        }
        DMQ dmq = (DMQ) C273418w.A0D(d8b.A05);
        Long l = dmq.A00;
        if (l != null) {
            AbstractC93744aC.A0O(dmq.A01).flowEndFail(l.longValue(), str, null);
            dmq.A00 = null;
        }
    }

    public static final void A02(D8b d8b, String str) {
        AbstractC22356AkH.A0T(d8b.A09).A08(str);
        DMQ dmq = (DMQ) C273418w.A0D(d8b.A05);
        Long l = dmq.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(dmq.A01, str, l.longValue());
        }
    }
}
