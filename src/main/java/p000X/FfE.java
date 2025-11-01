package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class FfE {
    public Context A00;
    public FbUserSession A01;
    public C34662GdG A02;
    public C33758FvC A03;
    public InterfaceC36343HOu A04;
    public String A05;

    public void A00(User user, String str) {
        NavigationTrigger navigationTriggerA02 = NavigationTrigger.A02(null, "contact_manager", str, null, null, null, false);
        InterfaceC36343HOu interfaceC36343HOu = this.A04;
        if (interfaceC36343HOu != null && interfaceC36343HOu.Bac()) {
            interfaceC36343HOu.CPm(navigationTriggerA02, user);
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("entrypoint", navigationTriggerA02);
        Context context = this.A00;
        C1289265n c1289265n = (C1289265n) AbstractC93744aC.A0c(context, 1, 68269);
        if (AbstractC272018e.A05(68485) == null || C31481Sx.A00()) {
            FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            if (AbstractC31971Xk.A00(c1289265n.A00)) {
                C1289265n.A02(fbUserSession, c1289265n, user, "all_connections_list");
                return;
            } else {
                C1289265n.A01(bundleA0G, c1289265n, user);
                return;
            }
        }
        C34234GDz c34234GDz = (C34234GDz) AbstractC93744aC.A0c(context, 1, 100213);
        FbUserSession fbUserSession2 = this.A01;
        C24750yX.A0G(fbUserSession2, 0);
        if (AbstractC31971Xk.A00(c34234GDz.A00)) {
            c34234GDz.A02(null, fbUserSession2, null, user, "all_connections_list");
        } else {
            c34234GDz.A04(bundleA0G, fbUserSession2, null, user);
        }
    }
}
