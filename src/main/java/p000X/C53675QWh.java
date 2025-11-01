package p000X;

/* renamed from: X.QWh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53675QWh {
    public final int A00;
    public final long A01;
    public final long A02;

    static {
        new C53675QWh(-9223372036854775807L, 0L, 0);
        new C53675QWh(-9223372036854775807L, 0L, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53675QWh(long j, long j2, int i) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = j >= 0;
        }
        AbstractC116205dI.A05(z);
        AbstractC116205dI.A05(j2 == -9223372036854775807L || j2 >= 0);
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }
}
