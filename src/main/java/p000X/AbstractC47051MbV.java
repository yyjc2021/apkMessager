package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.MbV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47051MbV {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "biometrics_unavailable";
            case 1:
                return "biometrics_unset";
            case 2:
                return "user_not_eligible";
            case 3:
                return ECE.A00(730);
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
