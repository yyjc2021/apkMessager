package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SSb extends TGa {
    public final float A00;

    public SSb(float f, float f2, float f3) {
        super.A00 = f;
        this.A01 = f2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = f3;
    }

    public boolean A00(float f, float f2, float f3) {
        if (AbstractC165607oQ.A01(f2, this.A01) > f || AbstractC165607oQ.A01(f3, super.A00) > f) {
            return false;
        }
        float f4 = this.A00;
        float fA01 = AbstractC165607oQ.A01(f, f4);
        return fA01 <= 1.0f || fA01 <= f4;
    }
}
