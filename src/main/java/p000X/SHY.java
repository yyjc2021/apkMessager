package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHY extends C0JW {
    public static final SHY A07;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;

    static {
        float f = AbstractC58509TKe.A00;
        float f2 = AbstractC58509TKe.A02;
        float f3 = AbstractC58509TKe.A01;
        SHY shy = new SHY();
        shy.A01 = 64.0f;
        shy.A02 = f;
        shy.A00 = f;
        shy.A06 = f2;
        shy.A04 = f2;
        shy.A05 = f3;
        shy.A03 = 4.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = shy;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHY) {
                SHY shy = (SHY) obj;
                if (!C59565TsU.A01(this.A01, shy.A01) || !C59565TsU.A01(this.A02, shy.A02) || !C59565TsU.A01(this.A00, shy.A00) || !C59565TsU.A01(this.A06, shy.A06) || !C59565TsU.A01(this.A04, shy.A04) || !C59565TsU.A01(this.A05, shy.A05) || !C59565TsU.A01(this.A03, shy.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A01), this.A02), this.A00), this.A06), this.A04), this.A05), this.A03);
    }
}
