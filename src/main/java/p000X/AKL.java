package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.xapp.messaging.xma.event.OnXmaRendered;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class AKL implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;

    public AKL(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A02 = C273518x.A00(BackgroundStartupDetector.ACTIVITY_CREATE_QUEUE_DRAINED);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C186288pk c186288pk;
        List list;
        C6EJ c6ej;
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.xma.event.OnXmaRendered")) {
            throw C18P.A0c(str);
        }
        OnXmaRendered onXmaRendered = (OnXmaRendered) interfaceC872644c;
        C24750yX.A0G(onXmaRendered, 0);
        C113955Wf c113955Wf = onXmaRendered.A00;
        C69U c69u = C69U.A00;
        if (c113955Wf.B09(c69u) == null || !C18N.A1X(C1CO.A08(), 36323281452159102L) || (c186288pk = (C186288pk) c113955Wf.B09(c69u)) == null || (list = (List) c186288pk.A00) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC21909AcT interfaceC21909AcT = (InterfaceC21909AcT) ((C186318pn) it.next()).A01;
            if ((interfaceC21909AcT instanceof C6EJ) && (c6ej = (C6EJ) interfaceC21909AcT) != null) {
                if (C18M.A00(85).equals(c6ej.A00)) {
                    return;
                }
                C0M4 c0m4 = this.A02.A00;
                C100884nR c100884nR = (C100884nR) c0m4.get();
                String str2 = ((AbstractC187088rA) c113955Wf).A08;
                if (c100884nR.A03("bloks_xma_refreshed", str2) == 0) {
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(this.A00, this.A01, 69441);
                    ThreadKey threadKey = this.A03;
                    long j = (ThreadKey.A0q(threadKey) || threadKey.A13()) ? threadKey.A02 : threadKey.A04;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59013Tgk(mailboxFeature, mailboxFutureImplA04, str2, 0, j), false);
                    mailboxFutureImplA04.addResultCallback(new C187678sK(c113955Wf, this, 23));
                    ((C100884nR) c0m4.get()).A06("bloks_xma_refreshed", str2);
                    return;
                }
                return;
            }
        }
    }
}
