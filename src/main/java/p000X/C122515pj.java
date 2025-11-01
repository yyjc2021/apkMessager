package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.5pj */
/* loaded from: classes4.dex */
public final class C122515pj extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56257Rz9(this, mailboxFutureImplA06, 10))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public void A01(MailboxCallback mailboxCallback, List list, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56267RzJ(i, 2, j, this, mailboxFutureImplA06, list))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
