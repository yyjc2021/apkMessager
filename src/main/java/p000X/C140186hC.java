package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.6hC */
/* loaded from: classes4.dex */
public final class C140186hC extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, PrivacyContext privacyContext, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C59009Tgg(i, 0, this, mailboxFutureImplA06, privacyContext))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public void A01(String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59010Tgh(this, mailboxFutureImplA04, str, 0, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A02(String str, String str2, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59015Tgm(this, mailboxFutureImplA04, str, str2, i, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
