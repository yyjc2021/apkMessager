package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AIV implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C62082rd A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C24750yX.A0I(context, interfaceC1519178w);
        if (!C9IB.A00(3, interfaceC1519178w) || this.A01 == null) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        String strA0l = C18O.A0l(C1CO.A08(), C18M.A00(201), 36884002318779892L);
        C205499ox c205499ox = (C205499ox) AbstractC272018e.A05(69361);
        Uri uriA0G = AbstractC93734aB.A0G(strA0l);
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0G(c205499ox.A00);
        AbstractC165627oS.A0c().A01(context, uriA0G, fbUserSession);
    }
}
