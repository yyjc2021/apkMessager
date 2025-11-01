package p000X;

/* renamed from: X.TsR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59562TsR implements Comparable {
    public int A00;
    public long A01;
    public Runnable A02;
    public volatile boolean A03;

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C59562TsR c59562TsR = (C59562TsR) obj;
        long j = this.A01;
        long j2 = c59562TsR.A01;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        int i = this.A00;
        int i2 = c59562TsR.A00;
        if (i >= i2) {
            return i <= i2 ? 0 : 1;
        }
        return -1;
    }
}
