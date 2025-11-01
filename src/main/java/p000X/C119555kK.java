package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5kK */
/* loaded from: classes4.dex */
public final class C119555kK extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(18, j, this, mailboxFutureImplA05))) {
            return;
        }
        mailboxFutureImplA05.cancel(false);
    }
}
