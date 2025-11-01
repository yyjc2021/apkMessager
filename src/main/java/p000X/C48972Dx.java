package p000X;

import android.graphics.Bitmap;

/* renamed from: X.2Dx */
/* loaded from: classes2.dex */
public final class C48972Dx extends C4KU {
    public final C2D0 A00;
    public final InterfaceC88494Ak A01;

    public C48972Dx(C2D0 c2d0, InterfaceC88494Ak interfaceC88494Ak) {
        C24750yX.A0G(interfaceC88494Ak, 1);
        this.A01 = interfaceC88494Ak;
        this.A00 = c2d0;
    }

    @Override // p000X.C4KU
    public C2D2 A04(Bitmap.Config config, int i, int i2) {
        C24750yX.A0G(config, 2);
        int iA01 = C2CG.A01(config, i, i2);
        InterfaceC88494Ak interfaceC88494Ak = this.A01;
        Bitmap bitmap = (Bitmap) interfaceC88494Ak.get(iA01);
        if (bitmap.getAllocationByteCount() < i * i2 * C2CG.A00(config)) {
            throw C18N.A0k();
        }
        bitmap.reconfigure(i, i2, config);
        return C2D2.A01(this.A00.A00, interfaceC88494Ak, bitmap);
    }
}
