package p000X;

/* renamed from: X.Ou8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51487Ou8 extends Qy5 {
    public long A00;
    public long A01;

    public static long A00(C6OJ c6oj, long j) {
        long jA0B = c6oj.A0B();
        if ((128 & jA0B) != 0) {
            return 8589934591L & ((((jA0B & 1) << 32) | c6oj.A0L()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // p000X.Qy5
    public String toString() {
        return AbstractC10760Rg.A0w("SCTE-35 TimeSignalCommand { ptsTime=", ", playbackPositionUs= ", " }", this.A01, this.A00);
    }
}
