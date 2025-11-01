package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CBM extends MailboxFeature {
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(C22463Am3.A00(this, mailboxFutureImplA05, 10))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }
}
