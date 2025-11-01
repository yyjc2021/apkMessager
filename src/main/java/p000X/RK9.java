package p000X;

/* loaded from: classes10.dex */
public final class RK9 implements Comparable {
    public long A00;
    public C53730QZt A01;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        RK9 rk9 = (RK9) obj;
        long j = this.A00 - rk9.A00;
        if (j < 0) {
            return -1;
        }
        if (j > 0) {
            return 1;
        }
        if (this.A01 != null) {
            return rk9.A01 != null ? 0 : 1;
        }
        return -1;
    }
}
