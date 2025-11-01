package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class KH7 implements InterfaceC75973eI {

    /* renamed from: $t */
    public final int f2421$t;
    public final Object A00;

    public KH7(Object obj, int i) {
        this.f2421$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75973eI
    public void CdA() {
        if (this.f2421$t != 0) {
            ((Drawable) this.A00).invalidateSelf();
            return;
        }
        JY2 jy2 = (JY2) this.A00;
        if (jy2.A00.isRecycled()) {
            return;
        }
        JY2.A00(jy2);
    }
}
