package p000X;

/* loaded from: classes8.dex */
public abstract class JEX {
    public static final Integer A00(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1440008444) {
                if (iHashCode != 3260) {
                    if (iHashCode == 3358 && str.equals("ig")) {
                        return C0RG.A01;
                    }
                } else if (str.equals("fb")) {
                    return C0RG.A0C;
                }
            } else if (str.equals("messaging")) {
                return C0RG.A0N;
            }
        }
        return C0RG.A00;
    }
}
