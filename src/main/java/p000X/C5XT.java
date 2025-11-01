package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.5XT */
/* loaded from: classes4.dex */
public final class C5XT {
    public final InterfaceC12540aG A02 = (InterfaceC12540aG) C272118f.A01(16518);
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(65663);

    public static final void A00(C5XU c5xu, C5XT c5xt, Integer num, Integer num2, Long l, String str) {
        C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) c5xt.A02, C1OD.A02, "messenger_odml_contact_ranking"), 114);
        if (c56332fO.A00.isSampled()) {
            c56332fO.A08(c5xu, "event_type");
            c56332fO.A0B("raw_client_time", Long.valueOf(((InterfaceC17960lN) c5xt.A00.A00.get()).now()));
            c56332fO.A0A("is_success", true);
            if (l != null) {
                c56332fO.A0B("last_run_at", l);
            }
            if (str != null) {
                c56332fO.A0C("mldw_counters", str);
            }
            if (num != null) {
                c56332fO.A0B("contacts_num", C18O.A0b(num));
            }
            if (num2 != null) {
                c56332fO.A0B("threads_num", C18O.A0b(num2));
            }
            c56332fO.Beo();
        }
    }

    public static final void A01(C5XU c5xu, C5XT c5xt, String str) {
        C56332fO c56332fO = new C56332fO(C1NF.A00((C1NF) c5xt.A02, C1OD.A02, "messenger_odml_contact_ranking"), 114);
        if (c56332fO.A00.isSampled()) {
            c56332fO.A08(c5xu, "event_type");
            c56332fO.A0B("raw_client_time", Long.valueOf(((InterfaceC17960lN) c5xt.A00.A00.get()).now()));
            c56332fO.A0A("is_success", false);
            c56332fO.A0C("error_msg", str);
            c56332fO.Beo();
        }
    }

    public final void A02(FbUserSession fbUserSession) {
        String strA0i = C18P.A0i();
        C28061Ce c28061CeA0N = AbstractC93744aC.A0N(C28061Ce.A01, AbstractC122935qb.A00, "odml_ranking_batch_id", ((FbUserSessionImpl) fbUserSession).A00);
        C48c c48cA0A = C273418w.A0A(this.A01);
        c48cA0A.CkF(c28061CeA0N, strA0i);
        c48cA0A.commit();
        A00(C5XU.CONTACT_RANKING_SCHEDULED, this, null, null, null, null);
    }

    public final void A03(String str) {
        C24750yX.A0G(str, 1);
        A01(C5XU.CONTACT_RANKING_EXECUTED, this, str);
    }
}
