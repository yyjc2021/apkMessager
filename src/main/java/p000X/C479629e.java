package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.29e */
/* loaded from: classes2.dex */
public final class C479629e extends MailboxFeature {
    public static L7B A00 = new C62422sC(10);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, PrivacyContext privacyContext, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new EG6(5, j, this, mailboxFutureImplA05, privacyContext))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }

    public void A01(MailboxCallback mailboxCallback, int i, int i2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (interfaceExecutorC879147rARm.CtE(new C56318S0m(mailboxFutureImpl, i, this, i2, 1))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    @NeverInline
    public void A02(MailboxCallback mailboxCallback, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new L71(this, mailboxFutureImplA05, str, 4))) {
            return;
        }
        mailboxFutureImplA05.cancel(false);
    }
}
