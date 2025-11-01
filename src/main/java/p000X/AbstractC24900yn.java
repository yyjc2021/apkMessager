package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.0yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC24900yn {
    public static String A00(int i) {
        switch (i) {
            case 1:
                return XplatRemoteAsset.UNKNOWN;
            case 2:
                return "controller_init";
            case 3:
                return "missed_event";
            case 4:
                return "timeout";
            case 5:
                return "new_start";
            case 6:
                return "condition_not_met";
            case 7:
            default:
                return AbstractC10760Rg.A0V("UNKNOWN REASON ", i);
            case 8:
                return "writer_exception";
            case 9:
                return "logout";
        }
    }
}
