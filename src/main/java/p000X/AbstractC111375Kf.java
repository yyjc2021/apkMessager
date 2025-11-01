package p000X;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.util.Log;

/* renamed from: X.5Kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC111375Kf {
    public static final String A00;

    static {
        String strA00 = C101804pE.A00("NetworkStateTracker");
        C24750yX.A0C(strA00);
        A00 = strA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C111385Kg A00(ConnectivityManager connectivityManager) {
        boolean z;
        C24750yX.A0G(connectivityManager, 0);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            z = activeNetworkInfo.isConnected();
        }
        boolean zHasCapability = false;
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                zHasCapability = networkCapabilities.hasCapability(16);
            }
        } catch (SecurityException e) {
            C101804pE.A01();
            Log.e(A00, "Unable to validate active network", e);
        }
        return new C111385Kg(z, zHasCapability, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
