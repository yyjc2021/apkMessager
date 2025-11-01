package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78873lZ {
    public final C273418w A00 = C273518x.A00(147528);

    public final void A00(final Intent intent, final Context context) {
        C24750yX.A0G(context, 1);
        if (context.getApplicationInfo().targetSdkVersion < 26) {
            C18O.A0M().A0H(context, intent);
            return;
        }
        InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) this.A00.A00.get();
        Runnable runnable = new Runnable() { // from class: X.5Us
            public static final String __redex_internal_original_name = "FgServiceUtil$launchForegroundService$1";

            @Override // java.lang.Runnable
            public final void run() {
                C09a.A00().A05().A0H(context, intent);
            }
        };
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        interfaceC88614Az.DDo(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311573371686324L) ? C0RG.A0N : C0RG.A0C, C0RG.A00, runnable, "start foreground service");
    }
}
