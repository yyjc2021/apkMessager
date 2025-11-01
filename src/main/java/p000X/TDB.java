package p000X;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes11.dex */
public final class TDB {
    public float A00;
    public float A01;
    public final Matrix A02 = AbstractC36435HSq.A0T();
    public final View A03;
    public final float[] A04;

    public TDB(View view, float[] fArr) {
        this.A03 = view;
        float[] fArr2 = (float[]) fArr.clone();
        this.A04 = fArr2;
        float f = fArr2[2];
        this.A00 = f;
        float f2 = fArr2[5];
        this.A01 = f2;
        fArr2[2] = f;
        fArr2[5] = f2;
        Matrix matrix = this.A02;
        matrix.setValues(fArr2);
        T9E.A02.A01(matrix, this.A03);
    }
}
