package p000X;

/* renamed from: X.JjO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41546JjO {
    public static final long A00 = System.nanoTime();

    public static final long A00(long j, long j2) {
        C06q c06q = C06q.A07;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? j < 0 ? C065606s.A02 : C065606s.A01 : JI5.A00(c06q, j, j2);
        }
        if (j == j2) {
            return 0L;
        }
        return ((-((j2 < 0 ? C065606s.A02 : C065606s.A01) >> 1)) << 1) + (((int) r5) & 1);
    }
}
