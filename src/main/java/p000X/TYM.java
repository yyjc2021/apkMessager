package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes11.dex */
public final class TYM implements InterfaceC60157UBm {
    public final int A00;
    public final int A01;
    public final U7H A02;

    public TYM(U7H u7h, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = u7h;
    }

    @Override // p000X.U7F
    public /* bridge */ /* synthetic */ InterfaceC60137UAc DKH(InterfaceC60042U5c interfaceC60042U5c) {
        return new TYZ(this.A02, this.A01, this.A00);
    }

    @Override // p000X.InterfaceC60157UBm
    public /* bridge */ /* synthetic */ InterfaceC60158UBn DKI(InterfaceC60042U5c interfaceC60042U5c) {
        return new TYZ(this.A02, this.A01, this.A00);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TYM)) {
            return false;
        }
        TYM tym = (TYM) obj;
        return tym.A01 == this.A01 && tym.A00 == this.A00 && C24750yX.areEqual(tym.A02, this.A02);
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, this.A01 * 31) + this.A00;
    }

    public TYM() {
        this(T9I.A00, MapboxConstants.ANIMATION_DURATION, 0);
    }
}
