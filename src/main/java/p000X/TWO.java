package p000X;

import android.animation.TypeEvaluator;

/* loaded from: classes11.dex */
public final class TWO implements TypeEvaluator {
    public float[] A00;

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Object evaluate(float f, Object obj, Object obj2) {
        float[] fArr = (float[]) obj;
        float[] fArr2 = (float[]) obj2;
        float[] fArr3 = this.A00;
        if (fArr3 == null) {
            fArr3 = new float[fArr.length];
        }
        for (int i = 0; i < fArr3.length; i++) {
            float f2 = fArr[i];
            AbstractC56225RyY.A1N(fArr3, i, fArr2[i] - f2, f, f2);
        }
        return fArr3;
    }
}
