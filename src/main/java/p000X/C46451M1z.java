package p000X;

/* renamed from: X.M1z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46451M1z extends AbstractC50878OgF {
    public C83373ty A00;
    public final C83373ty A01;

    public C46451M1z() {
        C83373ty c83373ty = C83373ty.A06;
        this.A00 = c83373ty;
        super.A00 = false;
        this.A01 = c83373ty;
    }

    @Override // p000X.AbstractC50878OgF
    public C83373ty A01() {
        return this.A01;
    }

    public final void A03(int i, int i2) {
        this.A00 = new C83373ty(30.0f, 1280, ((int) (((((i * i2) * 30) * 4) * 0.07d) / 1000.0d)) * 1024, 10, -1, false);
    }
}
