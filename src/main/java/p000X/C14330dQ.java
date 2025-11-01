package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.0dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14330dQ {
    public static final String[] A07 = {"rchar:", "wchar:", "syscr:", "syscw:", "read_bytes:", "write_bytes:", "cancelled_write_bytes:"};
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;

    public final C14330dQ A00(C14330dQ c14330dQ) {
        long j = this.A02 - c14330dQ.A02;
        long j2 = this.A05 - c14330dQ.A05;
        long j3 = this.A03 - c14330dQ.A03;
        long j4 = this.A06 - c14330dQ.A06;
        long j5 = this.A01 - c14330dQ.A01;
        long j6 = this.A04 - c14330dQ.A04;
        long j7 = this.A00 - c14330dQ.A00;
        C14330dQ c14330dQ2 = new C14330dQ();
        c14330dQ2.A02 = j;
        c14330dQ2.A05 = j2;
        c14330dQ2.A03 = j3;
        c14330dQ2.A06 = j4;
        c14330dQ2.A01 = j5;
        c14330dQ2.A04 = j6;
        c14330dQ2.A00 = j7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c14330dQ2;
    }

    @NeverInline
    public C14330dQ(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.A02 = j;
        this.A05 = j2;
        this.A03 = j3;
        this.A06 = j4;
        this.A01 = j5;
        this.A04 = j6;
        this.A00 = j7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
