package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C113215Ss extends MailboxFeature {
    @NeverInline
    public MailboxFutureImpl A00() {
        final InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C22442Alh(6, this, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.6FA
            @Override // p000X.AbstractC89134Dp
            public C4AO A00() {
                C113215Ss c113215Ss = this.A00;
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c113215Ss.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                if (!interfaceExecutorC879147rARm2.CtE(new C22442Alh(7, c113215Ss, this, mailboxFutureImpl2))) {
                    mailboxFutureImpl2.cancel(false);
                }
                return mailboxFutureImpl2;
            }
        }, mailboxFutureImpl))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }
}
