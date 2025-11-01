package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145016pm implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C43331vN A03;

    public C145016pm(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(49152);
        this.A03 = (C43331vN) C272118f.A01(68296);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Activity activity;
        Window window;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        Context context = this.A00;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null) {
            return;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(activity, 66203);
        FbUserSession fbUserSession = this.A01;
        if (C43331vN.A00(fbUserSession)) {
            ((C43341vO) C28231Dh.A01(activity, 67513)).A03(window, fbUserSession, migColorScheme);
        } else {
            ((C93774aF) C273418w.A0D(this.A02)).A02(window, migColorScheme);
        }
    }
}
