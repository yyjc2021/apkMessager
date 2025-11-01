package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;

/* renamed from: X.1UL */
/* loaded from: classes2.dex */
public final class C1UL {
    public static final String A00() {
        try {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            ConnectivityManager connectivityManager = (ConnectivityManager) C28231Dh.A01(contextA00, 131195);
            if (connectivityManager != null && !connectivityManager.isActiveNetworkMetered()) {
                return "unmetered";
            }
            int restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
            return restrictBackgroundStatus != 1 ? restrictBackgroundStatus != 2 ? restrictBackgroundStatus != 3 ? XplatRemoteAsset.UNKNOWN : "enabled" : "whitelisted" : "disabled";
        } catch (Exception unused) {
            return XplatRemoteAsset.UNKNOWN;
        }
    }
}
