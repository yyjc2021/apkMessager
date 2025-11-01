package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.0GY, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0GY {
    public static long A00;
    public static boolean A01;

    public static boolean A00(Context context) {
        NetworkInfo activeNetworkInfo;
        if (SystemClock.uptimeMillis() - A00 < LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
            return A01;
        }
        boolean z = false;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                if (activeNetworkInfo.isConnected()) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            C18960nH.A0H("lacrima", "Connectivity check failed", th);
            AbstractC23000uN.A00().C3q("CheckNetwork", th, null);
        }
        A01 = z;
        A00 = SystemClock.uptimeMillis();
        return z;
    }
}
