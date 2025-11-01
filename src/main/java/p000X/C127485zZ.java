package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.5zZ */
/* loaded from: classes4.dex */
public final class C127485zZ {
    public final C273418w A00 = C273518x.A00(16494);

    public final InterfaceC164137le A00(Context context, FbUserSession fbUserSession, Integer num, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324651546203941L)) {
            return new S23(context, new C81113ph((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00), num, str, 5505221));
        }
        Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
        if (activity == null) {
            return new InterfaceC164137le() { // from class: X.79s
                @Override // p000X.InterfaceC164137le
                public /* synthetic */ void CS6(int i, int i2) {
                }

                @Override // p000X.InterfaceC164137le
                public void disable() {
                }

                @Override // p000X.InterfaceC164137le
                public void enable() {
                }
            };
        }
        C81113ph c81113ph = new C81113ph((LightweightQuickPerformanceLogger) this.A00.A00.get(), num, str, 5505221);
        Window window = activity.getWindow();
        C24750yX.A0C(window);
        return new C127495za(window, c81113ph, false, false, false);
    }
}
