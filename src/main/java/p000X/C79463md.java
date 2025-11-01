package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.3md */
/* loaded from: classes3.dex */
public final class C79463md extends MailboxFeature {
    public MailboxFutureImpl A00() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new EDD(this, mailboxFutureImpl, 0))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public MailboxFutureImpl A01(MailboxCallback mailboxCallback, String str, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new C59002TgZ(this, mailboxFutureImpl, str, i, j))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }
}
