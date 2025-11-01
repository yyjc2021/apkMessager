package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5Rr */
/* loaded from: classes4.dex */
public final class C113045Rr extends MailboxFeature {
    public static L7B A00 = new C187448ro(2);

    public MailboxFutureImpl A00(Number number, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C5S8(mailboxFutureImpl, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.5S7
            public final /* synthetic */ C113045Rr A00;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C5S7(InterfaceExecutorC879147r interfaceExecutorC879147rARm2, C113045Rr this) {
                super(interfaceExecutorC879147rARm2);
                c113045Rr = this;
            }

            @Override // p000X.AbstractC89134Dp
            public C4AO A00() {
                C113045Rr c113045Rr = c113045Rr;
                L7B l7b = C113045Rr.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c113045Rr.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                if (!interfaceExecutorC879147rARm2.CtE(new C188448uV(2, c113045Rr, this, mailboxFutureImpl2))) {
                    mailboxFutureImpl2.cancel(false);
                }
                return mailboxFutureImpl2;
            }
        }, this, number, i, j))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    public void A01(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C187738sR(this, mailboxFutureImplA06, 20))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
