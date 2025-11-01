package p000X;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: X.Qxj, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54177Qxj implements InterfaceC21920Ace {
    public float[] A00;
    public int[] A01;

    private final void A00(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            A00((View) parent, fArr);
            A01(fArr, -view.getScrollX(), -view.getScrollY());
            A01(fArr, view.getLeft(), view.getTop());
        } else {
            view.getLocationInWindow(this.A01);
            A01(fArr, -view.getScrollX(), -view.getScrollY());
            A01(fArr, AbstractC50863Ofy.A0G(r2), r2[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        float[] fArr2 = this.A00;
        AbstractC52894PvI.A00(matrix, fArr2);
        AbstractC53814Qbp.A01(fArr, fArr2);
    }

    private final void A01(float[] fArr, float f, float f2) {
        float[] fArr2 = this.A00;
        TST.A02(fArr2);
        if (fArr2.length >= 16) {
            float fA00 = AbstractC50865Og0.A00(fArr2, 0.0f, AbstractC50865Og0.A00(fArr2, f2, fArr2[0] * f, 4), 8) + fArr2[12];
            float fA002 = AbstractC50865Og0.A00(fArr2, 0.0f, AbstractC50865Og0.A00(fArr2, f2, fArr2[1] * f, 5), 9) + fArr2[13];
            float fA003 = AbstractC50865Og0.A00(fArr2, 0.0f, AbstractC50865Og0.A00(fArr2, f2, fArr2[2] * f, 6), 10) + fArr2[14];
            float fA004 = AbstractC50865Og0.A00(fArr2, 0.0f, AbstractC50865Og0.A00(fArr2, f2, fArr2[3] * f, 7), 11) + fArr2[15];
            fArr2[12] = fA00;
            fArr2[13] = fA002;
            fArr2[14] = fA003;
            fArr2[15] = fA004;
        }
        AbstractC53814Qbp.A01(fArr, fArr2);
    }

    @Override // p000X.InterfaceC21920Ace
    public void ADC(View view, float[] fArr) {
        TST.A02(fArr);
        A00(view, fArr);
    }
}
