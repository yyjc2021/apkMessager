package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.81U, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C81U {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "text";
            case 1:
                return "image";
            case 2:
                return "video";
            case 3:
                return "audio";
            case 4:
                return "xma";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
