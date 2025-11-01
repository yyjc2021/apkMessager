package p000X;

import android.animation.ValueAnimator;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.HeaderBehavior;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jus */
/* loaded from: classes8.dex */
public final class C42067Jus implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f2281$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42067Jus(ImageView imageView, C37300Hmo c37300Hmo, float[] fArr, int i) {
        this.f2281$t = i;
        this.A02 = c37300Hmo;
        if (5 - i != 0) {
            this.A01 = fArr;
            this.A00 = imageView;
        } else {
            this.A00 = fArr;
            this.A01 = imageView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.View] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C37234Hkz c37234Hkz;
        char c;
        float[] fArr;
        Object obj;
        PathMeasure pathMeasure;
        switch (this.f2281$t) {
            case 0:
                AbstractC36680HbT.A00((C36624HaZ) this.A01, (C44871L9k) this.A00, (InterfaceC44543KyP) this.A02);
                break;
            case 1:
                C24750yX.A0G(valueAnimator, 0);
                C37234Hkz c37234Hkz2 = (C37234Hkz) this.A02;
                int i = C37234Hkz.A05;
                float f = c37234Hkz2.A02.A00;
                float f2 = ((C23950we) this.A01).element;
                Object animatedValue = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fA00 = AbstractC36435HSq.A00(f2, f, C18N.A00(animatedValue));
                PointF pointF = (PointF) c37234Hkz2.A02.A01;
                PointF pointF2 = (PointF) ((C03G) this.A00).element;
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                float fA002 = C18N.A00(animatedValue2);
                c37234Hkz2.A02 = new C36995Hgk(AbstractC36435HSq.A0X(AbstractC36435HSq.A00(pointF2.x, pointF.x, fA002), AbstractC36435HSq.A00(pointF2.y, pointF.y, fA002)), fA00);
                c37234Hkz = c37234Hkz2;
                c37234Hkz.invalidate();
                break;
            case 2:
                C24750yX.A0G(valueAnimator, 0);
                C57222Sj8 c57222Sj8 = (C57222Sj8) this.A01;
                Object animatedValue3 = valueAnimator.getAnimatedValue("x");
                C24750yX.A0K(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                float fA003 = C18N.A00(animatedValue3) * 0.1f;
                Drawable drawable = (Drawable) this.A00;
                c57222Sj8.A02 = fA003 * AbstractC22355AkG.A01(drawable);
                Object animatedValue4 = valueAnimator.getAnimatedValue("y");
                C24750yX.A0K(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                c57222Sj8.A03 = C18N.A00(animatedValue4) * 0.1f * AbstractC36437HSs.A0C(drawable);
                c37234Hkz = (View) this.A02;
                c37234Hkz.invalidate();
                break;
            case 3:
                ((HeaderBehavior) this.A00).A06((CoordinatorLayout) this.A02, (View) this.A01, AnonymousClass001.A01(valueAnimator.getAnimatedValue()));
                break;
            case 4:
                C37328Hnn.A00((View) this.A01, (View) this.A02, (C37328Hnn) this.A00, valueAnimator.getAnimatedFraction());
                break;
            case 5:
                c = 0;
                C24750yX.A0G(valueAnimator, 0);
                PathMeasure pathMeasure2 = ((C37300Hmo) this.A02).A04;
                float length = pathMeasure2.getLength() * AbstractC22361AkM.A00(valueAnimator);
                fArr = (float[]) this.A00;
                pathMeasure2.getPosTan(length, fArr, null);
                obj = this.A01;
                View view = (View) obj;
                view.setTranslationX(fArr[c]);
                view.setTranslationY(fArr[1]);
                break;
            case 6:
                c = 0;
                C24750yX.A0G(valueAnimator, 0);
                pathMeasure = ((C37300Hmo) this.A02).A05;
                float length2 = pathMeasure.getLength() * AbstractC22361AkM.A00(valueAnimator);
                fArr = (float[]) this.A01;
                pathMeasure.getPosTan(length2, fArr, null);
                obj = this.A00;
                View view2 = (View) obj;
                view2.setTranslationX(fArr[c]);
                view2.setTranslationY(fArr[1]);
                break;
            default:
                c = 0;
                C24750yX.A0G(valueAnimator, 0);
                pathMeasure = ((C37300Hmo) this.A02).A06;
                float length22 = pathMeasure.getLength() * AbstractC22361AkM.A00(valueAnimator);
                fArr = (float[]) this.A01;
                pathMeasure.getPosTan(length22, fArr, null);
                obj = this.A00;
                View view22 = (View) obj;
                view22.setTranslationX(fArr[c]);
                view22.setTranslationY(fArr[1]);
                break;
        }
    }

    @NeverInline
    public C42067Jus(int i, Object obj, Object obj2, Object obj3) {
        this.f2281$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj3;
    }
}
