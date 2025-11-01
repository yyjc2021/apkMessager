package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7qF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7qF implements InterfaceC30531Og {
    public final ThreadKey A00;
    public final C141726k5 A01;
    public final Context A02;
    public final FbUserSession A03;
    public final InterfaceC90084Ig A04;

    public C7qF(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC90084Ig, 4);
        this.A02 = context;
        this.A00 = threadKey;
        this.A03 = fbUserSession;
        this.A04 = interfaceC90084Ig;
        C273318u.A00(66646).get();
        this.A01 = new C141726k5(context, interfaceC90084Ig.BjJ(), fbUserSession);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            this.A01.A01();
        } else {
            C02M.A05("SafetyInterventionsEventHandler.onThreadOpened", -1655062785);
            try {
                this.A01.A02(this.A00);
                C02M.A00(1192650417);
            } catch (Throwable th) {
                C02M.A00(84794328);
                throw th;
            }
        }
    }
}
