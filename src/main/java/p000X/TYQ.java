package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYQ implements InterfaceC60156UBl {
    public int A00;
    public long A01;
    public long A02;
    public U7H A03;

    public TYQ() {
        U7H u7h = T9I.A00;
        this.A00 = MapboxConstants.ANIMATION_DURATION;
        this.A03 = u7h;
        this.A02 = 300000000L;
        this.A01 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC60156UBl
    public long Ako(float f, float f2, float f3) {
        return this.A01 + this.A02;
    }

    @Override // p000X.InterfaceC60156UBl
    public /* synthetic */ float AmH(float f, float f2, float f3) {
        return BMu(f, f2, f3, this.A01 + this.A02);
    }

    @Override // p000X.InterfaceC60156UBl
    public float BMj(float f, float f2, float f3, long j) {
        long j2 = j - this.A01;
        long j3 = this.A02;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        float fDFW = this.A03.DFW(this.A00 == 0 ? 1.0f : j2 / j3);
        return AbstractC56224RyX.A01(f, 1.0f - fDFW, f2, fDFW);
    }

    @Override // p000X.InterfaceC60156UBl
    public float BMu(float f, float f2, float f3, long j) {
        long j2 = j - this.A01;
        long j3 = this.A02;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        if (j3 == 0) {
            return f3;
        }
        return (BMj(f, f2, f3, j3) - BMj(f, f2, f3, j3 - 1000000)) * 1000.0f;
    }

    @Override // p000X.U7F
    public /* bridge */ /* synthetic */ InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        TYI tyi = new TYI(this);
        TYW tyw = new TYW();
        tyw.A00 = tyi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tyw;
    }
}
