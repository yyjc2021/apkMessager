package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.LigerHttpResponseHandler;

/* renamed from: X.MiQ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47456MiQ {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "token";
            case 2:
                return "error";
            case 3:
                return LigerHttpResponseHandler.DEFAULT_REASON;
            case 4:
                return XplatRemoteAsset.UNKNOWN;
            default:
                return "code";
        }
    }
}
