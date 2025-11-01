package p000X;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* renamed from: X.Jue, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42053Jue implements TypeEvaluator {
    public final float[] A02 = new float[9];
    public final float[] A01 = new float[9];
    public final Matrix A00 = AbstractC36435HSq.A0T();

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Object evaluate(float f, Object obj, Object obj2) {
        Matrix matrix = (Matrix) obj;
        Matrix matrix2 = (Matrix) obj2;
        C18P.A1I(matrix, matrix2);
        float[] fArr = this.A02;
        matrix.getValues(fArr);
        float[] fArr2 = this.A01;
        matrix2.getValues(fArr2);
        int i = 0;
        do {
            fArr2[i] = AbstractC36435HSq.A00(fArr2[i], fArr[i], f);
            i++;
        } while (i < 9);
        Matrix matrix3 = this.A00;
        matrix3.setValues(fArr2);
        return matrix3;
    }
}
