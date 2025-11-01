package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5Y4 */
/* loaded from: classes4.dex */
public final class C5Y4 extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56270RzM(2, this, mailboxFutureImplA06, z))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
