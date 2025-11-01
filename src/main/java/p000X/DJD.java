package p000X;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes6.dex */
public final class DJD implements InterfaceC75723dW {
    public final C42019Jtv A00;

    public DJD(C42019Jtv c42019Jtv) {
        this.A00 = c42019Jtv;
    }

    @Override // p000X.InterfaceC75723dW
    public void DAH(View view, int i, Rect rect) {
        C42019Jtv c42019Jtv = this.A00;
        int i2 = rect.left;
        int i3 = rect.top;
        c42019Jtv.A0E(view, i2, i3, rect.right - i2, rect.bottom - i3);
        c42019Jtv.A08();
    }
}
