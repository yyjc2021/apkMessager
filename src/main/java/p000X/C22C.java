package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.22C */
/* loaded from: classes2.dex */
public final class C22C extends MailboxFeature {
    public static L7B A00 = new C62422sC(4);

    @NeverInline
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, Number number, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (!interfaceExecutorC879147rA0I.CtE(new C56272RzO(0, this, mailboxFutureImplA06, number, z))) {
            mailboxFutureImplA06.A08();
        }
        return mailboxFutureImplA06;
    }

    public void A01(MailboxCallback mailboxCallback) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new C56234Ryi(this, mailboxFutureImplA06, 8))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }

    public void A02(MailboxCallback mailboxCallback, Number number, Number number2, String str, String str2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (interfaceExecutorC879147rA0I.CtE(new DT8(this, mailboxFutureImplA06, number, number2, str, str2))) {
            return;
        }
        mailboxFutureImplA06.A08();
    }
}
