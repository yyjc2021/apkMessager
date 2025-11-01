package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TYZ implements InterfaceC60158UBn {
    public final int A00;
    public final int A01;
    public final TYW A02;
    public final U7H A03;

    public TYZ(U7H u7h, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A03 = u7h;
        TYQ tyq = new TYQ();
        tyq.A00 = i;
        tyq.A03 = u7h;
        tyq.A02 = i * 1000000;
        tyq.A01 = i2 * 1000000;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TYI tyi = new TYI(tyq);
        TYW tyw = new TYW();
        tyw.A00 = tyi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = tyw;
    }

    @Override // p000X.InterfaceC60158UBn
    public int AjP() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60158UBn
    public int Akl() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ long Akp(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return (this.A00 + this.A01) * 1000000;
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ AbstractC57330SlU AmI(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3) {
        return this.A02.BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, Akp(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3));
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMk(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        return this.A02.BMk(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, j);
    }

    @Override // p000X.InterfaceC60137UAc
    public AbstractC57330SlU BMv(AbstractC57330SlU abstractC57330SlU, AbstractC57330SlU abstractC57330SlU2, AbstractC57330SlU abstractC57330SlU3, long j) {
        return this.A02.BMv(abstractC57330SlU, abstractC57330SlU2, abstractC57330SlU3, j);
    }

    @Override // p000X.InterfaceC60137UAc
    public /* synthetic */ boolean BYJ() {
        return false;
    }

    public TYZ() {
        this(T9I.A00, MapboxConstants.ANIMATION_DURATION, 0);
    }
}
