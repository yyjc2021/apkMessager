package p000X;

/* renamed from: X.06r */
/* loaded from: classes.dex */
public abstract class AbstractC065506r {
    public static final long A00(long j) {
        return (-4611686018426L > j || j >= 4611686018427L) ? (AbstractC066207a.A04(j, -4611686018427387903L, 4611686018427387903L) << 1) + 1 : (j * 1000000) << 1;
    }

    public static final long A01(C06q c06q, double d) {
        double dA00 = AbstractC17780kz.A00(c06q, C06q.A07, d);
        if (Double.isNaN(dA00)) {
            throw AnonymousClass001.A0L("Duration value cannot be NaN.");
        }
        long jA02 = C09670Ly.A02(dA00);
        return (-4611686018426999999L > jA02 || jA02 >= 4611686018427000000L) ? A00(C09670Ly.A02(AbstractC17780kz.A00(c06q, C06q.A05, d))) : jA02 << 1;
    }

    public static final long A03(C06q c06q, long j) {
        C06q c06q2 = C06q.A07;
        long jConvert = c06q.timeUnit.convert(4611686018426999999L, c06q2.timeUnit);
        return ((-jConvert) > j || j > jConvert) ? (AbstractC066207a.A04(C06q.A05.timeUnit.convert(j, c06q.timeUnit), -4611686018427387903L, 4611686018427387903L) << 1) + 1 : c06q2.timeUnit.convert(j, c06q.timeUnit) << 1;
    }

    public static final long A02(C06q c06q, int i) {
        long j = i;
        return c06q.compareTo(C06q.A08) <= 0 ? C06q.A07.timeUnit.convert(j, c06q.timeUnit) << 1 : A03(c06q, j);
    }
}
