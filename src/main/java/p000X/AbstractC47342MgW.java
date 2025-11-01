package p000X;

/* renamed from: X.MgW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47342MgW {
    public static final EnumC46617MHz A00(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -817598092) {
            if (str.equals("secondary")) {
                return EnumC46617MHz.A04;
            }
            return null;
        }
        if (iHashCode == -314765822) {
            if (str.equals("primary")) {
                return EnumC46617MHz.A03;
            }
            return null;
        }
        if (iHashCode == 1671672458 && str.equals("dismiss")) {
            return EnumC46617MHz.A02;
        }
        return null;
    }
}
