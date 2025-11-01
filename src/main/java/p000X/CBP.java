package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class CBP extends MailboxFeature {
    @NeverInline
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(C22463Am3.A00(this, mailboxFutureImplA05, 77))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }
}
