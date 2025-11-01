package p000X;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes11.dex */
public final class S8y extends S8z {
    @Override // p000X.AbstractC57338Slc
    public float A00(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p000X.AbstractC57338Slc
    public void A01(Matrix matrix, View view) {
        view.setAnimationMatrix(matrix);
    }

    @Override // p000X.AbstractC57338Slc
    public void A02(Matrix matrix, View view) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p000X.AbstractC57338Slc
    public void A03(Matrix matrix, View view) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // p000X.AbstractC57338Slc
    public void A04(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // p000X.S8z, p000X.AbstractC57338Slc
    public void A05(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // p000X.AbstractC57338Slc
    public void A06(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }
}
