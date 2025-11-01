package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CXv */
/* loaded from: classes6.dex */
public final class C26193CXv {
    public FbUserSession A00;

    public void A00() {
        CAi cAi = new CAi((C4GJ) AbstractC29061Hl.A06(this.A00, 16585));
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAi.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(C22463Am3.A00(cAi, mailboxFutureImplA04, 4))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A01() {
        C24750yX.A0G(this.A00, 0);
        if (AbstractC22998Av9.A00() && C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151700708L)) {
            A00();
        }
    }
}
