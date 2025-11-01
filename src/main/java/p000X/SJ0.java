package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes11.dex */
public final class SJ0 extends MailboxFeature {
    public static L7B A00 = new S0R(10);

    public MailboxFutureImpl A00(String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59013Tgk(this, mailboxFutureImpl, str, 3, j))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public void A01(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback2 != null) {
            mailboxFutureImpl2.D4A(mailboxCallback2);
        }
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (interfaceExecutorC879147rARm.CtE(new C59117TiU(mailboxFutureImpl2, mailboxFutureImpl, this, str, 1, j))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
        mailboxFutureImpl2.cancel(false);
    }

    public void A02(MailboxCallback mailboxCallback, Number number, String str, String str2, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl2.D4A(mailboxCallback);
        }
        if (interfaceExecutorC879147rARm.CtE(new C35653Gxc(mailboxFutureImpl2, number, this, mailboxFutureImpl, str2, str, i, 1))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
        mailboxFutureImpl2.cancel(false);
    }
}
