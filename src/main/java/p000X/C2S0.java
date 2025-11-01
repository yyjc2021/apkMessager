package p000X;

import android.view.animation.Interpolator;

/* renamed from: X.2S0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2S0 implements InterfaceC89594Fw {
    public final int A00;
    public final Interpolator A01;

    public C2S0(int i) {
        this(AbstractC51872Rq.A00, i);
    }

    @Override // p000X.InterfaceC89594Fw
    public C79Q AJY(C123395rR c123395rR) {
        return new C123405rS(this.A01, c123395rR, this.A00);
    }

    public C2S0(Interpolator interpolator, int i) {
        this.A00 = i;
        this.A01 = interpolator;
    }
}
