package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.mapbox.mapboxsdk.BuildConfig;

/* renamed from: X.3Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70273Kf {
    public static C113785Vk[] A00 = {new C113785Vk("armadillo_app_upgrade_screen_blocker", new long[]{2, 0, 1}, 1, 1783)};

    public static void A00(PrivacyContext privacyContext, String str, String str2) {
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 3, new Object[]{3, lA0Z, (byte) 1, BuildConfig.VERSION_NAME, 3, lA0Z, (byte) 1, str, 3, lA0Z, (byte) 1, str2}, A00);
    }
}
