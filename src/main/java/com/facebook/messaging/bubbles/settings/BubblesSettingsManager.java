package com.facebook.messaging.bubbles.settings;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC93734aB;
import p000X.C0M4;
import p000X.C112495Pa;
import p000X.C112525Pe;
import p000X.C112535Pf;
import p000X.C113995Wk;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C24N;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28051Cd;
import p000X.C48202Ak;
import p000X.C48c;

/* loaded from: classes4.dex */
public final class BubblesSettingsManager {
    public static final C112525Pe A06 = new C112525Pe();
    public final C273418w A00;
    public final C273418w A01 = C273518x.A00(82835);
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public BubblesSettingsManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 131210);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A00 = C273318u.A01(contextA002, 67037);
        this.A04 = C273518x.A00(100507);
        this.A02 = C273518x.A00(65663);
    }

    public final int A00() {
        if (Build.VERSION.SDK_INT >= 31) {
            return C112535Pf.A00.A01((NotificationManager) C273418w.A0D(this.A03));
        }
        if (((NotificationManager) C273418w.A0D(this.A03)).areBubblesAllowed()) {
            return 2;
        }
        StatusBarNotification[] activeNotifications = ((NotificationManager) C273418w.A0D(((C113995Wk) C273418w.A0D(this.A04)).A01)).getActiveNotifications();
        C24750yX.A0F(activeNotifications);
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            Notification notification = statusBarNotification.getNotification();
            C24750yX.A0C(notification);
            if ((notification.flags & 4096) != 0) {
                return 1;
            }
        }
        return 0;
    }

    public final void A01() {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        C0M4 c0m4 = this.A00.A00;
        boolean z = Settings.Global.getInt(((C48202Ak) c0m4.get()).A00.getContentResolver(), "notification_bubbles", 0) == 1;
        C0M4 c0m42 = this.A01.A00;
        ((C112495Pa) c0m42.get()).A07(fbUserSessionA02, z, "app_launched");
        FbUserSession fbUserSessionA022 = ((C19p) C272118f.A01(66011)).A02();
        ((C112495Pa) c0m42.get()).A06(fbUserSessionA022, "app_launched", A00());
        if (((C48202Ak) c0m4.get()).A01()) {
            C0M4 c0m43 = this.A02.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m43);
            C28051Cd c28051Cd = C1DM.A0Q;
            int iAtr = fbSharedPreferencesA0R.Atr(c28051Cd, -1);
            if (A00() != iAtr) {
                c0m4.get();
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA022, 0), 72343677515278472L)) {
                    boolean z2 = false;
                    if (iAtr == -1) {
                        C18N.A1I(C18P.A0U(c0m43), C1DM.A0Z, C18N.A0R(c0m43).Ac7(C24N.A09, false));
                    }
                    boolean zAc7 = C18N.A0R(c0m43).Ac7(C1DM.A0Z, false);
                    C48c c48cA0U = C18P.A0U(c0m43);
                    c48cA0U.Ck8(c28051Cd, A00());
                    c48cA0U.commit();
                    if (A00() != 0) {
                        if (!zAc7) {
                            return;
                        } else {
                            z2 = true;
                        }
                    }
                    if (z2 != zAc7) {
                        C18N.A1I(C18P.A0U(c0m43), C24N.A09, z2);
                    }
                }
            }
        }
    }
}
