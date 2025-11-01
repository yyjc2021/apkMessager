package p000X;

import android.net.ConnectivityManager;
import com.facebook.inject.FbInjector;

/* renamed from: X.3KG */
/* loaded from: classes2.dex */
public final class C3KG {
    public static final long A00() {
        Object systemService = FbInjector.A00().getSystemService("connectivity");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        if (connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()) != null) {
            return r0.getLinkDownstreamBandwidthKbps();
        }
        return 0L;
    }
}
