package p000X;

import android.app.NotificationManager;
import android.content.Context;

/* renamed from: X.5Hu, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5Hu {
    public static final C110855Hv A00(Context context) {
        NotificationManager notificationManager;
        Object systemService;
        C24750yX.A0G(context, 0);
        try {
            systemService = context.getSystemService("notification");
        } catch (NoClassDefFoundError e) {
            AbstractC19000nL.A05("NotificationSettingWrapper", e, C18M.A00(736));
            notificationManager = null;
        }
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            throw C0RU.createAndThrow();
        }
        notificationManager = (NotificationManager) systemService;
        C110855Hv c110855Hv = new C110855Hv();
        c110855Hv.A00 = notificationManager;
        return c110855Hv;
    }
}
