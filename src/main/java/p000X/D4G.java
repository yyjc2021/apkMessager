package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* loaded from: classes6.dex */
public final class D4G {
    public final C273418w A00 = C273318u.A00(82485);

    public static final void A00(FbUserSession fbUserSession, D4G d4g, InterfaceC30101E8n interfaceC30101E8n, List list) {
        Object objA0D = C273418w.A0D(d4g.A00);
        DWk dWk = new DWk(interfaceC30101E8n, list);
        CAo cAo = new CAo(AbstractC22359AkK.A0l(fbUserSession));
        C22463Am3 c22463Am3A00 = C22463Am3.A00(dWk, objA0D, 26);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAo.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22463Am3A00);
        if (interfaceExecutorC879147rARm.CtE(C22463Am3.A00(cAo, mailboxFutureImplA06, 7))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public void A01(FbUserSession fbUserSession, InterfaceC30100E8m interfaceC30100E8m, String str) {
        A00(fbUserSession, this, new DWj(interfaceC30100E8m, str), C24750yX.A07(str));
    }
}
