package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Cwb */
/* loaded from: classes6.dex */
public final class C27519Cwb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C26925Clo A01;
    public final /* synthetic */ C27354CtI A02;

    public C27519Cwb(FbUserSession fbUserSession, C26925Clo c26925Clo, C27354CtI c27354CtI) {
        this.A00 = fbUserSession;
        this.A02 = c27354CtI;
        this.A01 = c26925Clo;
    }

    public final void A00() {
        FbUserSession fbUserSession = this.A00;
        C119675ka c119675ka = (C119675ka) AbstractC29061Hl.A06(fbUserSession, 82000);
        long jA06 = AbstractC22355AkG.A06(fbUserSession);
        C27354CtI c27354CtI = this.A02;
        String strA0k = C18O.A0k(C1CO.A08(), 36885475493480055L);
        Integer numA0v = AbstractC22359AkK.A0v(C1CO.A08(), 36604000514350110L);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c119675ka.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DTI(c119675ka, mailboxFutureImplA04, new C25742CBg(c119675ka, interfaceExecutorC879147rARm), numA0v, strA0k, 0, jA06), false);
        mailboxFutureImplA04.addResultCallback(new C22463Am3(this.A01, c27354CtI, 57));
    }
}
