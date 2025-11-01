package p000X;

/* renamed from: X.5PR, reason: invalid class name */
/* loaded from: classes4.dex */
public class C5PR {
    public final long A00;
    public final long A01;
    public final long A02;

    public C5PR(long j, long j2, long j3) {
        this.A00 = j;
        this.A02 = j2;
        this.A01 = j3;
    }

    public final C5PR A00(C5PR c5pr) {
        return new C5PR(this.A00 + c5pr.A00, this.A02 + c5pr.A02, this.A01 + c5pr.A01);
    }
}
