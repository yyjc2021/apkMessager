package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Oji, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51081Oji {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "null_format";
            case 2:
                return "waiting_for_keys";
            case 3:
                return "no_output_buffer";
            case 4:
                return "surface_not_ready";
            case 5:
                return "force_end";
            case 6:
                return "buffer_below_threshold";
            default:
                return XplatRemoteAsset.UNKNOWN;
        }
    }
}
