package p000X;

/* renamed from: X.35t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C678035t extends M21 {
    public C60932pX A00;
    public C60322oT A01;

    @Override // p000X.M21
    public void A07(C3L3 c3l3, Exception exc, int i) {
        int i2;
        C24750yX.A0G(c3l3, 1);
        if (i != 1) {
            i2 = 3;
            if (i != 3) {
                i2 = 2;
            }
        } else {
            i2 = 1;
        }
        C60322oT c60322oT = this.A01;
        if (c60322oT != null) {
            if (exc != null && exc.getMessage() != null) {
                c60322oT.A00.markerAnnotate(11345739, c3l3.A00, "exception", exc.getMessage());
            }
            c60322oT.A00.markerEnd(11345739, c3l3.A00, i2 == 1 ? (short) 2 : (short) 3);
        }
        C60932pX.A00(this.A00, new C3JS(exc, null, i2));
    }
}
