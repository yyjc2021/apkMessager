package p000X;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import android.util.Log;

/* loaded from: classes9.dex */
public abstract class Ma4 {
    public static void A00(Notification service, Service id, int notification, int foregroundServiceType) {
        try {
            id.startForeground(notification, service, foregroundServiceType);
        } catch (ForegroundServiceStartNotAllowedException | SecurityException e) {
            C101804pE.A01();
            Log.w(ServiceC45032LLa.A04, "Unable to start foreground service", e);
        }
    }
}
