package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.6Fs */
/* loaded from: classes4.dex */
public final class C131266Fs extends MailboxFeature {
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA05, 7, j))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }

    public MailboxFutureImpl A01(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImpl, 9, j))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public void A02(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImpl, 8, j))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
