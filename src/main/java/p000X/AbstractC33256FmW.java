package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.FmW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33256FmW {
    public static final String A00(String str) {
        String str2;
        if (str != null) {
            String strA04 = C24750yX.A04(str);
            int iHashCode = strA04.hashCode();
            if (iHashCode != 612276834) {
                if (iHashCode != 1505216578) {
                    str2 = iHashCode == 1832981686 ? "incoming_group_call_ringout" : "missed_group_call";
                }
                if (strA04.equals(str2)) {
                    return strA04;
                }
            } else if (strA04.equals("group_ongoing_call")) {
                return strA04;
            }
        }
        return XplatRemoteAsset.UNKNOWN;
    }
}
