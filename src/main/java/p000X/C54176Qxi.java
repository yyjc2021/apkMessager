package p000X;

import android.graphics.Matrix;
import android.view.View;

/* renamed from: X.Qxi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54176Qxi implements InterfaceC21920Ace {
    public final Matrix A00 = AbstractC36435HSq.A0T();
    public final int[] A01 = AbstractC36435HSq.A1Z();

    @Override // p000X.InterfaceC21920Ace
    public void ADC(View view, float[] fArr) {
        Matrix matrix = this.A00;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        while (true) {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                int[] iArr = this.A01;
                view.getLocationOnScreen(iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                view.getLocationInWindow(iArr);
                matrix.postTranslate(iArr[0] - i, iArr[1] - i2);
                AbstractC52894PvI.A00(matrix, fArr);
                return;
            }
            view = (View) parent;
        }
    }
}
