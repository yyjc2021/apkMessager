package p000X;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public final class KA2 implements InterfaceC44551KyX {
    public ValueAnimator A00;
    public boolean A01;
    public boolean A02;

    @Override // p000X.InterfaceC44551KyX
    public void A6I(InterfaceC44257Kte interfaceC44257Kte) {
        this.A00.addListener(new Hh4(interfaceC44257Kte, this, 2));
    }

    @Override // p000X.InterfaceC44551KyX
    public boolean BV1() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44551KyX
    public void cancel() {
        this.A01 = false;
        this.A02 = true;
        this.A00.cancel();
    }

    @Override // p000X.InterfaceC44551KyX
    public void start() {
        this.A01 = true;
        this.A02 = false;
        C0ID.A00(this.A00);
    }
}
