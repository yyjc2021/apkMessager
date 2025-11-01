package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.zero.messenger.semi.ZeroMessengerNuxManager;

/* renamed from: X.1yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45311yv implements InterfaceC30531Og {
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStart")) {
            throw C18P.A0c(str);
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        ZeroMessengerNuxManager zeroMessengerNuxManager = (ZeroMessengerNuxManager) C272118f.A01(68589);
        synchronized (zeroMessengerNuxManager) {
            C24750yX.A0G(fbUserSessionA06, 0);
            if (ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("auto_messenger_nux") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("semi_free_messenger_nux") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("free_messenger_nux") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("semi_free_messenger_nux_optin") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A06("free_messenger_nux_optin") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A05("free_messenger_optout_nux") || ZeroMessengerNuxManager.A01(zeroMessengerNuxManager).A05("zero_fup_interstitial")) {
                ZeroMessengerNuxManager.A03(fbUserSessionA06, zeroMessengerNuxManager, C0RG.A0C);
            }
        }
    }
}
