package p000X;

/* renamed from: X.Mz1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48308Mz1 {
    public InterfaceC17960lN A00;
    public C0Js A01;

    public static long A00(C48673NGf c48673NGf, long j, long j2) {
        long elapsedRealtimeNanos = c48673NGf.A00.getElapsedRealtimeNanos();
        if (elapsedRealtimeNanos != 0 && Long.valueOf(elapsedRealtimeNanos) != null) {
            return (((j2 * 1000000) - elapsedRealtimeNanos) + 500000) / 1000000;
        }
        if (c48673NGf.A03() != null) {
            return j - c48673NGf.A03().longValue();
        }
        return Long.MIN_VALUE;
    }

    public long A01(C48673NGf c48673NGf) {
        return A00(c48673NGf, this.A00.now(), this.A01.now());
    }
}
