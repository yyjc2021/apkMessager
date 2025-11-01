package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes6.dex */
public final class Da6 implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C43331vN A03;
    public HeterogeneousMap A04;
    public boolean A05;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Activity activity;
        Window window;
        C24750yX.A0I(interfaceC872644c, str);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        Context context = this.A00;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
            return;
        }
        MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(activity, this.A05 ? 66204 : 66203);
        FbUserSession fbUserSession = this.A01;
        if (C43331vN.A00(fbUserSession)) {
            ((C43341vO) C28231Dh.A01(activity, 67513)).A03(window, fbUserSession, migColorSchemeA0h);
        } else {
            ((C93774aF) C273418w.A0D(this.A02)).A02(window, migColorSchemeA0h);
        }
    }
}
