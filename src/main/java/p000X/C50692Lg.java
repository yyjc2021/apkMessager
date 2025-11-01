package p000X;

/* renamed from: X.2Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50692Lg {
    public long A00;
    public long A01;
    public long A02;
    public boolean A03;
    public boolean A04;

    public static C50692Lg A00() {
        return new C50692Lg();
    }

    public final C1S6 A01() {
        long j = this.A00;
        if (j == 0 && this.A01 == 0 && this.A02 == 0) {
            throw AnonymousClass001.A0L("Should set at least some max size limit");
        }
        long j2 = this.A01;
        if (j2 == 0) {
            this.A01 = j;
            j2 = j;
        }
        long j3 = this.A02;
        if (j3 == 0) {
            this.A02 = j2;
            j3 = j2;
        }
        return new C1S6(j, j2, j3, this.A03, this.A04);
    }
}
