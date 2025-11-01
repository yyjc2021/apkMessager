package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes9.dex */
public final class MXJ {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final Void A00(ThreadKey threadKey, Integer num, int i, long j) {
        if (i < 0) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 66406);
        long j2 = threadKey.A01;
        L8H l8h = new L8H(this, 15);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, l8h);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35685Gyi(i, 4, j2, j, mailboxFeature, mailboxFutureImplA06, num), false);
        if (i <= 0) {
            return null;
        }
        C273418w.A0E(this.A01).execute(new RunnableC50063OBb(this, C18N.A1V(C1DO.A07, C1CO.A08(), 36314927741609052L)));
        return null;
    }
}
