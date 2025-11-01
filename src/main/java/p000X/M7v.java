package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7v extends L7I {
    @Override // p000X.L7I
    public final /* bridge */ /* synthetic */ InterfaceC880048b A01(Context context, Looper looper, C4H9 c4h9, InterfaceC881648u interfaceC881648u, C34951f2 c34951f2, Object obj) {
        Integer num = c34951f2.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
        if (num != null) {
            bundleA0G.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
        }
        bundleA0G.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundleA0G.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundleA0G.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundleA0G.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundleA0G.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundleA0G.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundleA0G.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundleA0G.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        C46502M8u c46502M8u = new C46502M8u(context, looper, c4h9, interfaceC881648u, c34951f2, 44);
        c46502M8u.A01 = c34951f2;
        c46502M8u.A00 = bundleA0G;
        c46502M8u.A02 = c34951f2.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46502M8u;
    }
}
