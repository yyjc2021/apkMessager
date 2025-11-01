package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class CBQ extends MailboxFeature {
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new C28276DSw(21, j, this, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return mailboxFutureImplA06;
    }
}
