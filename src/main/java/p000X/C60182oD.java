package p000X;

import android.app.NotificationManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.2oD */
/* loaded from: classes2.dex */
public final class C60182oD {
    public final NotificationManager A00;

    public C60182oD() {
        Object systemService = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getSystemService("notification");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            throw C0RU.createAndThrow();
        }
        this.A00 = (NotificationManager) systemService;
    }
}
