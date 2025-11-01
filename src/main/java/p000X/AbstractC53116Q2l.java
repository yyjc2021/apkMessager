package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Q2l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53116Q2l {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return C18M.A00(324);
            case 2:
                return C18M.A00(942);
            case 3:
                return "presence_on";
            case 4:
                return "presence_off";
            case 5:
                return "profile_switch_or_logout";
            case 6:
                return "profile_switch";
            case 7:
                return "retry_attempt";
            case 8:
                return XplatRemoteAsset.UNKNOWN;
            case 9:
                return "init_stream";
            case 10:
                return "fetch";
            default:
                return "app_cold_start";
        }
    }
}
