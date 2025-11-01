package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.Q6w, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53205Q6w {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 3:
                return "app_stopped";
            case 4:
                return "presence_on";
            case 5:
                return "presence_off";
            case 6:
                return "retry_attempt";
            case 7:
                return XplatRemoteAsset.UNKNOWN;
            case 8:
                return "fetch";
            case 9:
                return "full_fetch";
            case 10:
                return "profile_switch";
            default:
                return "session_end";
        }
    }
}
