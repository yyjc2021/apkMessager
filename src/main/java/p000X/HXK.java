package p000X;

/* loaded from: classes8.dex */
public abstract class HXK {
    public static final HVR A00(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -77771114) {
                if (iHashCode == 2527 && str.equals("ON")) {
                    return HVR.A04;
                }
            } else if (str.equals("WIFI_ONLY")) {
                return HVR.A05;
            }
        }
        return HVR.A03;
    }
}
