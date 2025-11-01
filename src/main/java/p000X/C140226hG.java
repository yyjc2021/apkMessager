package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6hG */
/* loaded from: classes4.dex */
public final class C140226hG extends MailboxFeature {
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA06, 15, j))) {
            mailboxFutureImplA06.cancel(false);
        }
        return mailboxFutureImplA06;
    }

    public void A01(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA04, 14, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A02(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA04, 11, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A03(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA04, 12, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    @NeverInline
    public void A04(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new Rz1(this, mailboxFutureImplA04, 13, j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A05(MailboxCallback mailboxCallback, PrivacyContext privacyContext, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new S1P(1, j, this, privacyContext, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
