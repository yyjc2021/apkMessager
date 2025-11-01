package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2S9 */
/* loaded from: classes2.dex */
public final class C2S9 extends MailboxFeature {
    public static L7B A00 = new C62422sC(3);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rA0I, mailboxCallback);
        if (!interfaceExecutorC879147rA0I.CtE(new C44875L9p(i, 0, this, mailboxFutureImplA05))) {
            mailboxFutureImplA05.A08();
        }
        return mailboxFutureImplA05;
    }

    @NeverInline
    public MailboxFutureImpl A01(MailboxCallback mailboxCallback, Number number, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new S1Q(2, j, this, mailboxFutureImpl, number))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }

    @NeverInline
    public MailboxFutureImpl A02(MailboxCallback mailboxCallback, Number number, String str, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rARm, mailboxCallback);
        if (!interfaceExecutorC879147rARm.CtE(new Th0(this, mailboxFutureImplA05, number, str, 0, j))) {
            mailboxFutureImplA05.cancel(false);
        }
        return mailboxFutureImplA05;
    }

    public MailboxFutureImpl A03(MailboxCallback mailboxCallback, String str, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new C44866L9e(this, mailboxFutureImpl, str, 1, z))) {
            mailboxFutureImpl.A08();
        }
        return mailboxFutureImpl;
    }

    public void A04(MailboxCallback mailboxCallback, Number number, Number number2, Number number3) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new ENV(0, number3, this, number, mailboxFutureImplA05, number2))) {
            return;
        }
        mailboxFutureImplA05.A08();
    }

    public void A05(MailboxCallback mailboxCallback, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(2);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new C44870L9j(this, mailboxFutureImpl, str, i, 1))) {
            return;
        }
        mailboxFutureImpl.A08();
    }

    @NeverInline
    public void A06(MailboxCallback mailboxCallback, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new C44870L9j(this, mailboxFutureImplA06, str, i, 0))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }

    public void A07(MailboxCallback mailboxCallback, String str, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new C44866L9e(this, mailboxFutureImplA05, str, 0, z))) {
            return;
        }
        mailboxFutureImplA05.A08();
    }
}
