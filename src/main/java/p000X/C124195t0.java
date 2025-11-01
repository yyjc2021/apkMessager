package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124195t0 extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C30190ECh(this, mailboxFutureImpl, 1))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
