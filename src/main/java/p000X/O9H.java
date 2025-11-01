package p000X;

import android.app.NotificationManager;
import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesUtil;

/* loaded from: classes9.dex */
public final class O9H implements Runnable {
    public static final String __redex_internal_original_name = "zaak";
    public final /* synthetic */ C49882O2j A00;

    public O9H(C49882O2j c49882O2j) {
        this.A00 = c49882O2j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.A00.A01;
        if (GooglePlayServicesUtil.A02.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (SecurityException unused) {
        }
    }
}
