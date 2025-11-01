package p000X;

import android.os.Bundle;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.GGt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34291GGt {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("unknown_navigation_trigger");

    public static final NavigationTrigger A00(Bundle bundle, NavigationTrigger navigationTrigger) {
        NavigationTrigger navigationTriggerA05;
        C24750yX.A0G(bundle, 0);
        if (bundle.containsKey("trigger2")) {
            navigationTriggerA05 = (NavigationTrigger) bundle.getParcelable("trigger2");
        } else {
            if (!bundle.containsKey("trigger")) {
                return navigationTrigger;
            }
            navigationTriggerA05 = NavigationTrigger.A05(bundle.getString("trigger"));
        }
        return navigationTriggerA05 == null ? A00 : navigationTriggerA05;
    }
}
