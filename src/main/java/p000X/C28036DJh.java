package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DJh */
/* loaded from: classes6.dex */
public final class C28036DJh implements InterfaceC44263Ktk {
    public FbUserSession A00;

    @Override // p000X.InterfaceC44263Ktk
    public void ChF(InterfaceC36416HRw interfaceC36416HRw, String str) {
        C24750yX.A0G(str, 0);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(this.A00, 65708);
        long jA00 = C8A2.A00(str);
        C22388Ako c22388AkoA00 = C22388Ako.A00(interfaceC36416HRw, 80);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new C28276DSw(14, jA00, mailboxFeature, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
