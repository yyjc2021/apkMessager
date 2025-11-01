package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.23O */
/* loaded from: classes2.dex */
public final class C23O extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56234Ryi(this, mailboxFutureImpl, 18))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public void A01(MailboxCallback mailboxCallback, Number number, Object obj, Object obj2, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C82d(mailboxFutureImpl, this, number, obj, obj2, j))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
