package p000X;

/* renamed from: X.5mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC120815mk {
    public static final int A00;
    public static final int A01;
    public static final int A02;
    public static final int A03;
    public static final int A04;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        A00 = enumC45451zD.A00();
        A03 = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        A02 = enumC45451zD2.A00();
        A04 = enumC45451zD2.A00();
        A01 = EnumC45451zD.A04.A00();
    }

    public static final int A00(Integer num, int i) {
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? A01 : A04;
        }
        if (i == 2) {
            return A03;
        }
        if (i != 3) {
            return A02;
        }
        return 14;
    }
}
