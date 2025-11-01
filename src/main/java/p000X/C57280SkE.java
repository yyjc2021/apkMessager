package p000X;

/* renamed from: X.SkE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57280SkE {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public float A0D;
    public float A0E;
    public float A0F;
    public boolean A0G;
    public float[] A0H;

    public final void A00(float f) {
        float f2 = (this.A0B == -1.0f ? this.A08 - f : f - this.A07) * this.A06;
        float f3 = 0.0f;
        if (f2 > 0.0f) {
            f3 = 1.0f;
            if (f2 < 1.0f) {
                float f4 = f2 * 100.0f;
                int i = (int) f4;
                float[] fArr = this.A0H;
                float f5 = fArr[i];
                f3 = f5 + ((f4 - i) * (fArr[i + 1] - f5));
            }
        }
        double d = f3 * 1.5707964f;
        this.A0A = (float) Math.sin(d);
        this.A09 = (float) Math.cos(d);
    }
}
