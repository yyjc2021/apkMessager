package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.1SD, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1SD {
    public static String A00(int i, boolean z, boolean z2) {
        return z ? "missing_config" : z2 ? "always_on" : i != 1 ? i != 2 ? i != 3 ? XplatRemoteAsset.UNKNOWN : "per_user" : "per_session" : "random_sampling";
    }
}
