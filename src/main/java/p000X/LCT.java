package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LCT extends AbstractC63362tn {

    /* renamed from: $t */
    public final int f2688$t = 4;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCT(LBZ lbz) {
        super("get_seen_count_for_message");
        this.A00 = lbz;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        switch (this.f2688$t) {
            case 0:
                N15 n15 = (N15) this.A00;
                if (n15.A00) {
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(n15.A07);
                    long jA0B = AbstractC22358AkJ.A0B(n15.A0A);
                    int i = n15.A01;
                    PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(n15.A06)).A00("335567417973647");
                    L8H l8h = new L8H(n15, 4);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
                    if (interfaceExecutorC879147rARm.CtE(new NsG(i, 3, jA0B, mailboxFutureImplA06, privacyContextA00, mailboxFeatureA0Z))) {
                        return;
                    }
                    mailboxFutureImplA06.cancel(false);
                    return;
                }
                return;
            case 1:
                C48167Mv9 c48167Mv9 = (C48167Mv9) this.A00;
                C28061Ce c28061Ce = C48167Mv9.A06;
                MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z(c48167Mv9.A02);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm2, new L7P(mailboxFeatureA0Z2, mailboxFutureImplA04, 4), false);
                L8H.A00(mailboxFutureImplA04, c48167Mv9, 6);
                return;
            case 2:
                C57137Sgj c57137Sgj = (C57137Sgj) this.A00;
                Iterator it = c57137Sgj.A01.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    AbstractC42681u7.A02(null, null, new C22494AmY(next, null, 39), c57137Sgj.A02, 3);
                }
                return;
            case 3:
                C02M.A05(".onObservedStoredProcedureChanged", 1624911779);
                try {
                    ((MYL) this.A00).A00();
                    C02M.A00(-1794211369);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-637017353);
                    throw th;
                }
            default:
                LBZ.A00((LBZ) this.A00);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCT(MYL myl) {
        super("presence_state_for_all_users");
        this.A00 = myl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCT(N15 n15) {
        super("get_user_control_action_state");
        this.A00 = n15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCT(C57137Sgj c57137Sgj) {
        super("orca_threads_query_for_stored_proc_change_listener");
        this.A00 = c57137Sgj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCT(C48167Mv9 c48167Mv9) {
        super("latest_unseen_jewel_notification_timestamp");
        this.A00 = c48167Mv9;
    }
}
