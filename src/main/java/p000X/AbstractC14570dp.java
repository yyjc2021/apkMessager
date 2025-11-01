package p000X;

/* renamed from: X.0dp */
/* loaded from: classes.dex */
public abstract class AbstractC14570dp {
    public static final String A01(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, i);
            C24750yX.A0C(string);
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j2 * j3);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        String string2 = Long.toString(j3, i);
        C24750yX.A0C(string2);
        String string3 = Long.toString(j4, i);
        C24750yX.A0C(string3);
        return AbstractC10760Rg.A0Z(string2, string3);
    }

    public static final double A00(int i) {
        return (Integer.MAX_VALUE & i) + (((i >>> 31) << 30) * 2.0d);
    }
}
