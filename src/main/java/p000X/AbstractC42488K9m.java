package p000X;

import android.graphics.Rect;
import android.view.View;

/* renamed from: X.K9m */
/* loaded from: classes8.dex */
public abstract class AbstractC42488K9m implements InterfaceC75723dW {
    public void A00() {
        if (this instanceof C37940I1k) {
            ((C37940I1k) this).A00.A07();
        }
    }

    public void A01(View view) {
        if (this instanceof C37940I1k) {
            C24750yX.A0G(view, 0);
            I01 i01 = ((C37940I1k) this).A00;
            i01.A0A(view);
            i01.A08();
        }
    }

    public void A02(View view, int i, int i2) {
        if (this instanceof C37940I1k) {
            I01 i01 = ((C37940I1k) this).A00;
            i01.A0D(view, i, i2);
            i01.A08();
        }
    }

    @Override // p000X.InterfaceC75723dW
    public void DAH(View view, int i, Rect rect) {
        if (this instanceof C37940I1k) {
            I01 i01 = ((C37940I1k) this).A00;
            int i2 = rect.left;
            int i3 = rect.top;
            i01.A0E(view, i2, i3 + i, rect.right - i2, rect.bottom - i3);
            i01.A08();
        }
    }
}
