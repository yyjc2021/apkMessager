package p000X;

/* loaded from: classes11.dex */
public final class TG4 {
    public float A00 = 0.0f;
    public float A01 = 0.0f;
    public float A08 = 0.0f;
    public float A09 = 0.0f;
    public float A07 = 0.0f;
    public float A04 = 0.0f;
    public float A05 = 0.0f;
    public float A06 = 0.0f;
    public float A03 = -3.4028235E38f;
    public float A02 = Float.MAX_VALUE;

    public final void A00(float f) {
        this.A08 += this.A00 * f;
        this.A09 = AbstractC066207a.A01(this.A09 + (this.A01 * f), this.A03, this.A02);
        this.A04 += f * this.A07;
    }

    public final void A01(TFF tff, float f) {
        C24750yX.A0G(tff, 0);
        tff.A05 += this.A08 * f;
        tff.A06 += this.A09 * f;
        tff.A02 += this.A04 * f;
        tff.A03 += this.A05 * f;
        tff.A04 += f * this.A06;
    }
}
