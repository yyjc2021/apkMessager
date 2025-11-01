package p000X;

import android.os.Build;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Pvu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52932Pvu {
    public static boolean A00() {
        String str = Build.FINGERPRINT;
        if (str.startsWith("generic") || str.startsWith(XplatRemoteAsset.UNKNOWN) || Build.MODEL.contains("google_sdk")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (str2.contains("Emulator") || str2.contains(AnonymousClass000.A00(93)) || Build.MANUFACTURER.contains("Genymotion")) {
            return true;
        }
        return (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT);
    }
}
