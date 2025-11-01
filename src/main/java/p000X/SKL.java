package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class SKL extends SkB {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0032 A[PHI: r4
      0x0032: PHI (r4v4 float) = (r4v2 float), (r4v6 float) binds: [B:23:0x0030, B:19:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.SkB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(long j) {
        float f;
        super.A00(j);
        super.A03 = this.A0A.B7n(this.A06);
        super.A00 = this.A08.B7n(this.A06);
        float f2 = j / 1000.0f;
        float f3 = this.A00;
        if (f3 > 0.0f) {
            float f4 = this.A02;
            if (f4 >= 0.0f) {
                if (f3 < 0.0f) {
                    f4 = this.A02;
                    if (f4 > 0.0f) {
                        f = f4 + (((((-f4) * 15.0f) / f3) + 5.0f) * f3 * f2);
                        this.A02 = f;
                        this.A01 *= 1.0f - (10.0f * f2);
                    }
                }
                f = this.A02 + (f3 * f2);
                this.A02 = f;
            }
        }
        float fA00 = AbstractC18590mV.A00(f, this.A04, this.A03);
        this.A02 = fA00;
        super.A04 += this.A01 * f2;
        this.A05 += fA00 * f2;
        super.A01 += super.A02 * f2;
    }

    public void A01(C59124Tic c59124Tic) {
        U8H u8hBH2;
        this.A07 = c59124Tic;
        super.A04 = 0.0f;
        this.A05 = 0.0f;
        this.A06 = 0L;
        this.A09 = c59124Tic.A07.BH2();
        C59124Tic c59124Tic2 = this.A07;
        if (c59124Tic2 instanceof C25813CDz) {
            float fAVs = ((C25813CDz) c59124Tic2).A02.AVs();
            C59128Tig c59128Tig = new C59128Tig();
            c59128Tig.A01 = fAVs;
            c59128Tig.A00 = 1000.0f;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            u8hBH2 = c59128Tig;
        } else {
            u8hBH2 = c59124Tic2.A08.BH2();
        }
        this.A0A = u8hBH2;
        this.A08 = this.A07.A0B.BH2();
        super.A01 = c59124Tic.A04.AVs();
        super.A02 = c59124Tic.A03.AVs();
        this.A01 = c59124Tic.A05.AVs();
        this.A02 = c59124Tic.A06.AVs();
        this.A00 = c59124Tic.A01.AVs();
        float f = Float.POSITIVE_INFINITY;
        if (c59124Tic.A09) {
            float f2 = this.A02;
            this.A04 = f2 < 0.0f ? f2 : Float.NEGATIVE_INFINITY;
            if (f2 > 0.0f) {
                f = f2;
            }
        } else {
            this.A04 = Float.NEGATIVE_INFINITY;
        }
        this.A03 = f;
    }
}
