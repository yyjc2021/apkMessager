package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import java.lang.ref.WeakReference;

/* renamed from: X.5o5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121635o5 {
    public final C273418w A01 = C273518x.A00(131098);
    public final C273418w A02 = C273518x.A00(3);
    public final C273418w A00 = AbstractC93734aB.A0W();

    public static final boolean A00(Context context, FbUserSession fbUserSession, C121635o5 c121635o5, InterfaceC58382jU interfaceC58382jU, InterstitialTrigger interstitialTrigger, Object obj) {
        boolean z;
        if (interfaceC58382jU instanceof InterfaceC162227iO) {
            ((InterfaceC162227iO) interfaceC58382jU).Cgx(context, interstitialTrigger, obj);
            z = true;
        } else {
            z = false;
        }
        if (interfaceC58382jU instanceof InterfaceC165337nn) {
            Intent intentAu6 = ((InterfaceC165337nn) interfaceC58382jU).Au6(context, fbUserSession);
            if (intentAu6 == null) {
                return false;
            }
            intentAu6.setFlags(268435456 | intentAu6.getFlags());
            if (!(interfaceC58382jU instanceof C60992pd)) {
                ((C10E) ((C06I) C273418w.A0D(c121635o5.A02)).A05.get()).A0B(context, intentAu6);
                return true;
            }
            ((C60992pd) interfaceC58382jU).A09(context, intentAu6, fbUserSession);
        } else if (!z) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(interfaceC58382jU, "Unknown InterstitialController: ", AnonymousClass001.A0k()));
        }
        return true;
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, C121635o5 c121635o5, InterstitialTrigger interstitialTrigger, Class cls, Object obj) {
        C0M4 c0m4 = c121635o5.A01.A00;
        InterfaceC58382jU interfaceC58382jUA0T = ((C58342jQ) c0m4.get()).A0T(fbUserSession, interstitialTrigger, cls);
        if (interfaceC58382jUA0T == null) {
            return false;
        }
        ((C58342jQ) c0m4.get()).A0Y().A00(fbUserSession, interfaceC58382jUA0T.AuD());
        return A00(context, fbUserSession, c121635o5, interfaceC58382jUA0T, interstitialTrigger, obj);
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC21941Ad0 interfaceC21941Ad0, InterstitialTrigger interstitialTrigger, WeakReference weakReference) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(weakReference, 1);
        C24750yX.A0G(interstitialTrigger, 2);
        C24750yX.A0G(interfaceC21941Ad0, 3);
        C1CI c1ci = (C1CI) this.A00.A00.get();
        c1ci.A09("Starting the interstitial async should occur off the UI thread.");
        try {
            C58342jQ c58342jQ = (C58342jQ) this.A01.A00.get();
            C58342jQ.A01(c58342jQ).A00();
            try {
                if (C58342jQ.A02(fbUserSession, c58342jQ, interstitialTrigger, InterfaceC58382jU.class) != null) {
                    c1ci.A04(new AV3(fbUserSession, interfaceC21941Ad0, this, interstitialTrigger, weakReference));
                }
            } finally {
                C58342jQ.A01(c58342jQ).A01();
            }
        } catch (RuntimeException e) {
            C18960nH.A0Q("InterstitialStartHelper", e, "maybeStartInterstitialAsync threw exception while trying to prefetch interstitial");
        }
    }
}
