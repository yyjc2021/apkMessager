package p000X;

/* renamed from: X.JlM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41663JlM {
    public static final float[] A01 = {1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    public C1P1 A00 = new C1P1(8);

    public void A00(float f, float f2, long j) {
        boolean zA1P;
        C1P1 c1p1 = this.A00;
        synchronized (c1p1) {
            zA1P = AnonymousClass001.A1P(c1p1.A01, c1p1.A03.length);
        }
        C40191J4f c40191J4f = zA1P ? (C40191J4f) c1p1.A01() : new C40191J4f();
        c40191J4f.A00 = f;
        c40191J4f.A01 = f2;
        c40191J4f.A02 = j;
        c1p1.A04(c40191J4f);
    }
}
