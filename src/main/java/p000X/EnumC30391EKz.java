package p000X;

/* renamed from: X.EKz, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public enum EnumC30391EKz {
    A09(0),
    A01(1),
    A0B(2),
    A03(3),
    A02(4),
    A04(5),
    A05(6),
    A06(7),
    A08(8),
    A07(9),
    A0A(10);

    public Integer mValue;

    EnumC30391EKz(int i) {
        this.mValue = num;
    }

    public static EnumC30391EKz A00(Integer num) {
        if (num == null) {
            return null;
        }
        for (EnumC30391EKz enumC30391EKz : values()) {
            Integer num2 = enumC30391EKz.mValue;
            if (num2 != null && num2.equals(num)) {
                return enumC30391EKz;
            }
        }
        return A09;
    }
}
