package p000X;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;

/* loaded from: classes6.dex */
public final class DBK implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ValueAnimator A00;
    public final /* synthetic */ PathMeasure A01;
    public final /* synthetic */ C45441zC A02;
    public final /* synthetic */ C45441zC A03;
    public final /* synthetic */ float[] A04;

    public DBK(ValueAnimator valueAnimator, PathMeasure pathMeasure, C45441zC c45441zC, C45441zC c45441zC2, float[] fArr) {
        this.A00 = valueAnimator;
        this.A01 = pathMeasure;
        this.A04 = fArr;
        this.A02 = c45441zC;
        this.A03 = c45441zC2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fA00 = AbstractC22361AkM.A00(this.A00);
        PathMeasure pathMeasure = this.A01;
        float length = pathMeasure.getLength() * fA00;
        float[] fArr = this.A04;
        pathMeasure.getPosTan(length, fArr, null);
        AbstractC22354AkF.A1M(this.A02, fArr[0]);
        AbstractC22354AkF.A1M(this.A03, fArr[1]);
    }
}
