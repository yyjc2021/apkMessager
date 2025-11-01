package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.77t, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77t implements InterfaceC30531Og {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;

    public C77t(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = C273318u.A00(68882);
        this.A02 = C273318u.A00(69411);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
            throw C18P.A0c(str);
        }
        FbUserSession fbUserSession = this.A01;
        this.A03.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325441820252642L)) {
            C77u c77u = (C77u) this.A02.A00.get();
            Context context = this.A00;
            C0M4 c0m4 = c77u.A02.A00;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
            C28061Ce c28061Ce = C1DM.A5G;
            String str2 = ((FbUserSessionImpl) fbUserSession).A00;
            C28081Cg c28081Cg = C28061Ce.A01;
            if (fbSharedPreferences.Atr(c28081Cg.A03(c28061Ce, str2), -1) == 39) {
                c77u.A00(fbUserSession, context);
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Co4(c28081Cg.A03(c28061Ce, str2));
                c48cA0U.commit();
            }
        }
    }
}
