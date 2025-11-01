package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.messaging.chatheads.service.ChatHeadService;

/* renamed from: X.Maa */
/* loaded from: classes9.dex */
public abstract class AbstractC47007Maa {
    public static final View A00(Context context) {
        Activity activityA00;
        Window window;
        View decorView;
        ORO oro = (ORO) AnonymousClass039.A00(context, ORO.class);
        if (oro != null) {
            C56319S0n c56319S0n = ((ChatHeadService) oro).A06;
            if (c56319S0n != null) {
                return c56319S0n.A16();
            }
            return null;
        }
        if (context == null || (activityA00 = C0A0.A00(context)) == null || (window = activityA00.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.findViewById(R.id.content);
    }
}
