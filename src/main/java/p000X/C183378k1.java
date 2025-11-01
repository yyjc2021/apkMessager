package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.8k1 */
/* loaded from: classes5.dex */
public final class C183378k1 extends MailboxFeature {
    public static L7B A00 = new C187448ro(0);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(3, j, this, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public C5Qk A01(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl2.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new S1P(0, j, this, mailboxFutureImpl2, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
            mailboxFutureImpl2.cancel(false);
        }
        return new C5Qk(mailboxFutureImpl, mailboxFutureImpl2);
    }
}
