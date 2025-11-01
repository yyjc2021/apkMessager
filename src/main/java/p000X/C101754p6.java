package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.4p6 */
/* loaded from: classes4.dex */
public final class C101754p6 extends MailboxFeature {
    public static L7B A00 = new C30204ECx(1);

    public MailboxFutureImpl A00() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C49634Nru(mailboxFutureImplA04, this, 1))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A01() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C49634Nru(mailboxFutureImplA04, this, 2))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A02() {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (!interfaceExecutorC879147rA0I.CtE(new C49634Nru(mailboxFutureImplA04, this, 3))) {
            mailboxFutureImplA04.A08();
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A03(Number number, Number number2, Number number3, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new NsC(this, mailboxFutureImplA04, number, number2, number3, list))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A04(Number number, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (!interfaceExecutorC879147rA0I.CtE(new C35643Gws(4, this, number, mailboxFutureImplA04, list))) {
            mailboxFutureImplA04.A08();
        }
        return mailboxFutureImplA04;
    }
}
