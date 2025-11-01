package p000X;

/* loaded from: classes11.dex */
public final class TZT implements U7Q {
    public long A00;
    public boolean A01;

    @Override // p000X.U7Q
    public long AAh() {
        if (this.A01) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.A00 - System.nanoTime());
    }
}
