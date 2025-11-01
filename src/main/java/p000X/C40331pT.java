package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;

/* renamed from: X.1pT */
/* loaded from: classes2.dex */
public final class C40331pT {
    public final NotificationManager A00;
    public final Context A01;
    public final C1Ae A04;
    public final C40341pU A05 = (C40341pU) C272118f.A01(66069);
    public final C40351pV A03 = (C40351pV) C272118f.A01(68117);
    public final C273418w A02 = C273518x.A00(66066);

    public C40331pT(C1Ae c1Ae) {
        Object systemService;
        this.A04 = c1Ae;
        Context context = (Context) AbstractC272018e.A08(null, c1Ae.A00.A00, 66026);
        this.A01 = context;
        NotificationManager notificationManager = null;
        try {
            systemService = context.getSystemService("notification");
        } catch (NoClassDefFoundError e) {
            AbstractC19000nL.A04("SystemLevelNotificationSetting", "Failed to initialize notification managers", e);
        }
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            throw C0RU.createAndThrow();
        }
        notificationManager = (NotificationManager) systemService;
        this.A00 = notificationManager;
    }

    public static final boolean A00(NotificationManager notificationManager) {
        return AbstractC57812iO.A01(notificationManager);
    }

    public final void A01() {
        NotificationManager notificationManager = this.A00;
        if (notificationManager == null || notificationManager.areNotificationsEnabled()) {
            return;
        }
        Context context = this.A01;
        AbstractC10200Or.A02(context, AbstractC33232Fm8.A00(context));
    }

    public final boolean A02() {
        int i;
        NotificationManager notificationManager;
        if (!A03() || (i = Build.VERSION.SDK_INT) < 29 || (notificationManager = this.A00) == null) {
            return false;
        }
        return i >= 31 ? A00(notificationManager) : notificationManager.areBubblesAllowed();
    }

    public final boolean A03() {
        NotificationManager notificationManager = this.A00;
        return (notificationManager == null || notificationManager.areNotificationsEnabled()) && ((InterfaceC879447u) this.A02.A00.get()).BZb();
    }
}
