package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class F89 extends MailboxFeature {
    public static L7B A00 = new F8A(2);

    public void A00(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback2);
        mailboxFutureImplA04.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C35646Gwv(24, j, mailboxFutureImplA06, this, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public void A01(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback2);
        mailboxFutureImplA04.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new DTF(3, j2, j, this, mailboxFutureImplA04, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }
}
