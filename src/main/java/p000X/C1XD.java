package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.1XD */
/* loaded from: classes2.dex */
public final class C1XD extends MailboxFeature {
    public static L7B A00 = new C62422sC(0);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, List list) {
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(this);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, mailboxCallback);
        if (!interfaceExecutorC879147rA0I.CtE(new C56235Ryj(1, this, mailboxFutureImplA06, list))) {
            mailboxFutureImplA06.A08();
        }
        return mailboxFutureImplA06;
    }
}
