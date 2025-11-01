package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8WE */
/* loaded from: classes5.dex */
public final class C8WE {
    public InterfaceC76223ei A00;
    public final C273418w A01 = C273518x.A00(68574);

    public void A00(FbUserSession fbUserSession, E7G e7g, ThreadKey threadKey, long j) {
        this.A00 = new InterfaceC76223ei() { // from class: X.8WH
            public final /* synthetic */ long A00;
            public final /* synthetic */ FbUserSession A01;
            public final /* synthetic */ C8WE A02;
            public final /* synthetic */ E7G A03;
            public final /* synthetic */ ThreadKey A04;

            public C8WH(FbUserSession fbUserSession2, C8WE this, E7G e7g2, ThreadKey threadKey2, long j2) {
                c8we = this;
                fbUserSession = fbUserSession2;
                threadKey = threadKey2;
                j = j2;
                e7g = e7g2;
            }

            @Override // p000X.InterfaceC76223ei
            public final void CXC(Set set) {
                if (set.contains("get_thread_point_query_ttrc")) {
                    C8WE c8we = c8we;
                    FbUserSession fbUserSession2 = fbUserSession;
                    ThreadKey threadKey2 = threadKey;
                    long j2 = j;
                    E7G e7g2 = e7g;
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession2, 65699);
                    long jA0w = threadKey2.A0w();
                    PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(c8we.A01)).A00("345313076639571");
                    DT0 dt0 = new DT0(0, j2, fbUserSession2, c8we, e7g2);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dt0);
                    if (interfaceExecutorC879147rA0P.CtE(new ELY(1, jA0w, mailboxFeature, mailboxFutureImplA06, privacyContextA00))) {
                        return;
                    }
                    mailboxFutureImplA06.cancel(false);
                }
            }

            @Override // p000X.InterfaceC76223ei
            public /* synthetic */ void CXD(Set set, Map map) {
            }
        };
        C23K c23k = (C23K) C1C7.A02(null, fbUserSession2, 66145);
        InterfaceC76223ei interfaceC76223ei = this.A00;
        if (interfaceC76223ei == null) {
            throw AnonymousClass001.A0O();
        }
        c23k.A00(interfaceC76223ei);
    }
}
