package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;

/* loaded from: classes5.dex */
public final class AQL implements Runnable {
    public static final String __redex_internal_original_name = "CoplayImplementation$showPermissionAcceptedFailedNotification$1";
    public final /* synthetic */ CoplayImplementation A00;

    public AQL(CoplayImplementation coplayImplementation) {
        this.A00 = coplayImplementation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayImplementation coplayImplementation = this.A00;
        C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
        if (c8kb != null) {
            C8KB.A01(c8kb, C9Z8.A0H, coplayImplementation.A00.getString(2132021044));
        }
    }
}
