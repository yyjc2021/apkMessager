package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6hE */
/* loaded from: classes4.dex */
public final class C140206hE extends MailboxFeature {
    public static L7B A00 = new C187448ro(1);

    @NeverInline
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, Number number) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new C44867L9g(4, number, this, mailboxFutureImplA05))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }

    public void A01(MailboxCallback mailboxCallback, long j, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C49637Nrx(this, mailboxFutureImplA05, j, z))) {
            return;
        }
        mailboxFutureImplA05.cancel(false);
    }
}
