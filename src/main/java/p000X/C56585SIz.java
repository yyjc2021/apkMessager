package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.SIz */
/* loaded from: classes11.dex */
public final class C56585SIz extends MailboxFeature {
    public static L7B A00 = new S0R(0);

    public MailboxFutureImpl A00(String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59114TiR(this, mailboxFutureImpl, str, str2, 2))) {
            mailboxFutureImpl.A08();
        }
        return mailboxFutureImpl;
    }

    public MailboxFutureImpl A01(String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rA0I);
        if (!interfaceExecutorC879147rA0I.CtE(new C59114TiR(this, mailboxFutureImpl, str, str2, 1))) {
            mailboxFutureImpl.A08();
        }
        return mailboxFutureImpl;
    }
}
