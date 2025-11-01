package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: X.2ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC57952ie {
    public static final boolean A00(Context context) {
        C24750yX.A0G(context, 0);
        try {
            Object systemService = context.getSystemService("connectivity");
            if (systemService == null) {
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                throw C0RU.createAndThrow();
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e) {
            C18960nH.A0H("NetworkUtils", "Unable to check internet", e);
            return false;
        }
    }
}
