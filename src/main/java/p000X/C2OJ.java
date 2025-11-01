package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import java.util.List;

/* renamed from: X.2OJ */
/* loaded from: classes2.dex */
public final class C2OJ extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, PrivacyContext privacyContext, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C59029Th1(mailboxFutureImplA06, privacyContext, this, str, i, 1))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public void A01(MailboxCallback mailboxCallback, PrivacyContext privacyContext, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56241Ryq(4, this, mailboxFutureImpl, privacyContext, list))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    public void A02(MailboxCallback mailboxCallback, PrivacyContext privacyContext, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C56272RzO(1, this, privacyContext, mailboxFutureImpl, z))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }
}
