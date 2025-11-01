package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.4kY */
/* loaded from: classes4.dex */
public final class C99364kY extends MailboxFeature {
    public static L7B A00 = new C56254Rz6(0);

    public MailboxFutureImpl A00() {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (!interfaceExecutorC879147rA0I.CtE(new C56257Rz9(this, mailboxFutureImplA04, 1))) {
            mailboxFutureImplA04.A08();
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A01() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C56257Rz9(this, mailboxFutureImplA04, 2))) {
            mailboxFutureImplA04.A08();
        }
        return mailboxFutureImplA04;
    }
}
