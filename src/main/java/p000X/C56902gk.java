package p000X;

import android.telephony.SubscriptionManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.2gk */
/* loaded from: classes2.dex */
public final class C56902gk {
    public static final C56902gk A00 = new C56902gk();

    public static final void A00(FbUserSession fbUserSession, QuickPerformanceLogger quickPerformanceLogger, int i, int i2) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(quickPerformanceLogger, 1);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287066655719L)) {
            C56982gs c56982gsA00 = ((C56912gl) C272118f.A01(67307)).A00();
            quickPerformanceLogger.markerAnnotate(i, i2, "sim_phone_count", c56982gsA00.A0R());
            SubscriptionManager subscriptionManager = c56982gsA00.A02;
            quickPerformanceLogger.markerAnnotate(i, i2, "sim_active_subscription_count", (subscriptionManager == null || !c56982gsA00.A0G.A03.A08("android.permission.READ_PHONE_STATE")) ? -1 : subscriptionManager.getActiveSubscriptionInfoCount());
        }
    }

    public static final void A01(C1GO c1go, FbNetworkManager fbNetworkManager, QuickPerformanceLogger quickPerformanceLogger, int i, int i2) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        C24750yX.A0G(c1go, 4);
        C24750yX.A0G(fbNetworkManager, 5);
        quickPerformanceLogger.markerAnnotate(i, i2, "end_network_state", fbNetworkManager.A0R());
        quickPerformanceLogger.markerAnnotate(i, i2, "end_network_type", fbNetworkManager.A0H());
        quickPerformanceLogger.markerAnnotate(i, i2, "end_app_state_is_background", c1go.A0I());
        quickPerformanceLogger.markerAnnotate(i, i2, "asl_session_id", c1go.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(FbUserSession fbUserSession, C1GO c1go, FbNetworkManager fbNetworkManager, QuickPerformanceLogger quickPerformanceLogger, int i, int i2) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(quickPerformanceLogger, 1);
        C24750yX.A0G(c1go, 4);
        C24750yX.A0G(fbNetworkManager, 5);
        quickPerformanceLogger.markerAnnotate(i, i2, "start_network_state", fbNetworkManager.A0R());
        quickPerformanceLogger.markerAnnotate(i, i2, "start_network_type", fbNetworkManager.A0H());
        quickPerformanceLogger.markerAnnotate(i, i2, "start_app_state_is_background", c1go.A0I());
        quickPerformanceLogger.markerAnnotate(i, i2, "app_launch_time_in_ms", c1go.A0Y);
        quickPerformanceLogger.markerAnnotate(i, i2, "start_time_since_app_launch_ms", c1go.A09());
        quickPerformanceLogger.markerAnnotate(i, i2, "is_app_started_in_background", c1go.A0E().toString());
        quickPerformanceLogger.markerAnnotate(i, i2, "is_app_first_run_on_upgrade", C1GO.A05());
        if (c1go.A0b <= 0) {
            z = c1go.A0j > 0;
        }
        quickPerformanceLogger.markerAnnotate(i, i2, "was_app_foregrounded", z);
        C08600Gd c08600Gd = C08600Gd.A00;
        quickPerformanceLogger.markerAnnotate(i, i2, "firstComponentName", c08600Gd.A09);
        quickPerformanceLogger.markerAnnotate(i, i2, "firstComponentType", c08600Gd.A0A);
        quickPerformanceLogger.markerAnnotate(i, i2, "first_component_action", c08600Gd.A0B);
        A00(fbUserSession, quickPerformanceLogger, i, i2);
    }
}
