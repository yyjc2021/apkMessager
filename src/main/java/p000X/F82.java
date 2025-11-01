package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class F82 extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(C35681Gye.A00(this, mailboxFutureImplA06, 28, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
