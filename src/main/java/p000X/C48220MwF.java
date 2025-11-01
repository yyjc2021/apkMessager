package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.messaging.chatheads.service.ChatHeadService;

/* renamed from: X.MwF */
/* loaded from: classes9.dex */
public final class C48220MwF {
    public View A00(Context context) {
        ORO oro = (ORO) AnonymousClass039.A00(context, ORO.class);
        if (oro != null) {
            C56319S0n c56319S0n = ((ChatHeadService) oro).A06;
            if (c56319S0n != null) {
                return c56319S0n.A16();
            }
            return null;
        }
        Activity activityA00 = C0A0.A00(context);
        if (activityA00 == null) {
            throw AnonymousClass001.A0O();
        }
        Window window = activityA00.getWindow();
        if (window != null) {
            return window.getDecorView();
        }
        return null;
    }
}
