package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.2Wf */
/* loaded from: classes2.dex */
public final class C52662Wf {
    public final C273418w A00;
    public final C273418w A01;
    public final Map A02;

    public C52662Wf(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65610);
        this.A00 = C273518x.A00(16422);
        this.A02 = Collections.synchronizedMap(new HashMap());
    }

    public final void A00() {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A01.A00.get();
        C62232rt c62232rt = new C62232rt(this, 30);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C62912sz(mailboxFeature, mailboxFutureImpl, 17))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
