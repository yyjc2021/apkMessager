package p000X;

/* loaded from: classes11.dex */
public final class SKK extends SKL {
    public float A00;
    public float A01;
    public C25813CDz A02;

    @Override // p000X.SKL, p000X.SkB
    public void A00(long j) {
        super.A00(j);
        float f = this.A06;
        if (f < 333.0f) {
            ((SKL) this).A00 = 0.0f;
        } else {
            ((SKL) this).A00 = this.A01;
        }
        ((SKL) this).A01 = (1.0f - AbstractC066207a.A01(f / 1000.0f, 0.0f, 1.0f)) * this.A00;
    }
}
