package p000X;

/* renamed from: X.J6t, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40256J6t {
    public C37131Hj2 A00;

    public final void A00(float f) {
        C37131Hj2 c37131Hj2 = this.A00;
        if (c37131Hj2 != null) {
            float fA01 = AbstractC066207a.A01(f, 0.0f, 1.0f);
            if (AbstractC165607oQ.A01(c37131Hj2.A01, fA01) <= 0.005f && !c37131Hj2.getBounds().isEmpty()) {
                float fA012 = (AbstractC22355AkG.A01(c37131Hj2) - (c37131Hj2.A02 * (c37131Hj2.A04 - 1))) / c37131Hj2.A04;
                if (AbstractC165607oQ.A01(fA01 * fA012, fA012 * c37131Hj2.A01) <= 1.5f) {
                    return;
                }
            }
            c37131Hj2.A01 = f;
            c37131Hj2.invalidateSelf();
        }
    }
}
