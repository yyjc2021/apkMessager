package p000X;

/* renamed from: X.SnR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57446SnR {
    public static long A00(long j) {
        if (j == 0 || j == 1) {
            return j + 1;
        }
        long jHighestOneBit = Long.highestOneBit(j);
        return jHighestOneBit != j ? jHighestOneBit << 1 : j;
    }
}
