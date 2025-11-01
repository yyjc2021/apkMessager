package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.27o */
/* loaded from: classes2.dex */
public final class C476027o extends MailboxFeature {
    public static L7B A00 = new C62422sC(11);

    public MailboxFutureImpl A00(PrivacyContext privacyContext) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56235Ryj(13, this, mailboxFutureImpl, privacyContext))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public void A01(String str, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C56251Rz2(mailboxFutureImplA04, this, str, i, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
