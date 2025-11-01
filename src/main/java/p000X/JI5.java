package p000X;

/* loaded from: classes8.dex */
public abstract class JI5 {
    public static final long A00(C06q c06q, long j, long j2) {
        long j3 = j - j2;
        if (((j3 ^ j) & ((j3 ^ j2) ^ (-1))) >= 0) {
            return AbstractC065506r.A03(c06q, j3);
        }
        C06q c06q2 = C06q.A05;
        if (c06q.compareTo(c06q2) < 0) {
            long jConvert = c06q.timeUnit.convert(1L, c06q2.timeUnit);
            return C065606s.A06(AbstractC065506r.A03(c06q2, (j / jConvert) - (j2 / jConvert)), AbstractC065506r.A03(c06q, (j % jConvert) - (j2 % jConvert)));
        }
        return ((-((j3 < 0 ? C065606s.A02 : C065606s.A01) >> 1)) << 1) + (((int) r5) & 1);
    }
}
