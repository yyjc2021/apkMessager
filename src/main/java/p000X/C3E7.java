package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.3E7, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3E7 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "inbox";
            case 1:
                return "community_tab";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
