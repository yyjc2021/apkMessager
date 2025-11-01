package p000X;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import redex.C$StoreFenceHelper;

/* renamed from: X.QpA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54102QpA implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float A00;
    public final /* synthetic */ float A01;
    public final /* synthetic */ float A02;
    public final /* synthetic */ float A03;
    public final /* synthetic */ float A04;
    public final /* synthetic */ float A05;
    public final /* synthetic */ float A06;
    public final /* synthetic */ float A07;
    public final /* synthetic */ QX5 A08;
    public final /* synthetic */ C52668PrL A09;

    public C54102QpA(QX5 qx5, C52668PrL c52668PrL, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.A08 = qx5;
        this.A06 = f;
        this.A02 = f2;
        this.A07 = f3;
        this.A03 = f4;
        this.A09 = c52668PrL;
        this.A04 = f5;
        this.A00 = f6;
        this.A05 = f7;
        this.A01 = f8;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        HandlerC51359Orf handlerC51359Orf;
        C24750yX.A0G(valueAnimator, 0);
        Object animatedValue = valueAnimator.getAnimatedValue();
        C24750yX.A0K(animatedValue, AbstractC76793hO.A00(0));
        float fA00 = C18N.A00(animatedValue);
        QX5 qx5 = this.A08;
        float fA002 = AbstractC36435HSq.A00(this.A02, this.A06, fA00);
        float fA003 = AbstractC36435HSq.A00(this.A03, this.A07, fA00);
        R2L r2l = this.A09.A04;
        float fA004 = AbstractC36435HSq.A00(this.A00, this.A04, fA00);
        float fA005 = AbstractC36435HSq.A00(this.A01, this.A05, fA00);
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        C52668PrL c52668PrL = qx5.A05;
        int i = c52668PrL.A03;
        int i2 = c52668PrL.A02;
        QT2.A01(rectA0Y, i, i2);
        int iCenterX = rectA0Y.centerX();
        int iCenterY = rectA0Y.centerY();
        int iWidth = rectA0Y.width() / 2;
        int iWidth2 = rectA0Y.width() / 2;
        int i3 = iCenterX - (iWidth / 2);
        rectA0Y.left = i3;
        int i4 = iCenterY - (iWidth2 / 2);
        rectA0Y.top = i4;
        rectA0Y.right = i3 + iWidth;
        rectA0Y.bottom = i4 + iWidth2;
        Matrix matrixA01 = AbstractC54009Qli.A01(i, i2, c52668PrL.A01, c52668PrL.A00);
        matrixA01.invert(matrixA01);
        matrixA01.postTranslate(fA002, fA003);
        RectF rectF = new RectF(rectA0Y);
        matrixA01.mapRect(rectF);
        rectA0Y.left = (int) rectF.left;
        rectA0Y.top = (int) rectF.top;
        rectA0Y.right = (int) rectF.right;
        rectA0Y.bottom = (int) rectF.bottom;
        int i5 = c52668PrL.A01;
        int i6 = c52668PrL.A00;
        C52871Pur c52871Pur = new C52871Pur();
        c52871Pur.A00 = fA004;
        c52871Pur.A01 = fA005;
        c52871Pur.A04 = rectA0Y;
        c52871Pur.A03 = i5;
        c52871Pur.A02 = i6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!r2l.A0S || (handlerC51359Orf = r2l.A0I) == null) {
            return;
        }
        C18N.A1C(handlerC51359Orf, c52871Pur, 0);
    }
}
