package p000X;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.quicksilver.views.loading.progress.CircularProgressView;
import com.facebook.quicksilver.views.loading.progress.ProgressTextView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.As2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22808As2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: $t */
    public final int f1015$t;
    public final Object A00;

    @NeverInline
    public C22808As2(C45441zC c45441zC, int i) {
        this.f1015$t = i;
        this.A00 = c45441zC;
    }

    public static Object A00(C22808As2 c22808As2, Object obj) {
        C24750yX.A0G(obj, 0);
        return c22808As2.A00;
    }

    public static void A01(ValueAnimator valueAnimator, Object obj, int i) {
        valueAnimator.addUpdateListener(new C22808As2(obj, i));
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object animatedValue;
        String str;
        CircularProgressView circularProgressView;
        float fA00;
        FbTextView fbTextView;
        float fA002;
        Object objA0n;
        switch (this.f1015$t) {
            case 0:
            case 17:
                C24750yX.A0G(valueAnimator, 0);
                Object animatedValue2 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                ((C45441zC) this.A00).A00(animatedValue2);
                return;
            case 1:
                C24750yX.A0G(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Float";
                C24750yX.A0K(animatedValue, str);
                AbstractC22352AkD.A1U(this.A00, animatedValue);
                return;
            case 2:
                C24750yX.A0G(valueAnimator, 0);
                Object animatedValue3 = valueAnimator.getAnimatedValue();
                if (animatedValue3 == null) {
                    C24750yX.A0K(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
                    throw C0RU.createAndThrow();
                }
                int iIntValue = ((Number) animatedValue3).intValue();
                View view = (View) this.A00;
                view.getLayoutParams().height = iIntValue;
                view.requestLayout();
                return;
            case 3:
                C24750yX.A0G(valueAnimator, 0);
                fA00 = AbstractC22361AkM.A00(valueAnimator);
                C667330b c667330b = (C667330b) this.A00;
                FbTextView fbTextView2 = c667330b.A0T;
                if (fbTextView2 != null) {
                    fbTextView2.setRotation(c667330b.A03 + ((C09670Ly.A01(100.0f * fA00) % 10 >= 5 ? 1 : -1) * 10));
                }
                fbTextView = c667330b.A0T;
                if (fbTextView == null) {
                    return;
                }
                fA002 = 1.0f - fA00;
                fbTextView.setAlpha(fA002);
                return;
            case 4:
                C24750yX.A0G(valueAnimator, 0);
                float fA003 = AbstractC22361AkM.A00(valueAnimator);
                C667330b c667330b2 = (C667330b) this.A00;
                LithoView lithoView = c667330b2.A0E;
                if (lithoView != null) {
                    lithoView.setScaleX(fA003);
                }
                LithoView lithoView2 = c667330b2.A0E;
                if (lithoView2 != null) {
                    lithoView2.setScaleY(fA003);
                    return;
                }
                return;
            case 5:
            case 6:
                fbTextView = ((C667330b) A00(this, valueAnimator)).A0S;
                if (fbTextView != null) {
                    fA002 = AbstractC22361AkM.A00(valueAnimator);
                    fbTextView.setAlpha(fA002);
                    return;
                }
                return;
            case 7:
                C667330b c667330b3 = (C667330b) A00(this, valueAnimator);
                Object animatedValue4 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
                C667330b.A0A(c667330b3, AnonymousClass001.A01(animatedValue4));
                return;
            case 8:
                C667330b c667330b4 = (C667330b) A00(this, valueAnimator);
                fbTextView = c667330b4.A0V;
                if (fbTextView != null) {
                    fA00 = AbstractC22361AkM.A00(valueAnimator);
                    fbTextView.setX(fbTextView.getX() + (10.0f * fA00 * c667330b4.A02));
                    fA002 = 1.0f - fA00;
                    fbTextView.setAlpha(fA002);
                    return;
                }
                return;
            case 9:
                FbTextView fbTextView3 = ((C667330b) A00(this, valueAnimator)).A0V;
                if (fbTextView3 != null) {
                    fbTextView3.setY(fbTextView3.getY() + (10.0f * AbstractC22361AkM.A00(valueAnimator)));
                    return;
                }
                return;
            case 10:
                C667330b c667330b5 = (C667330b) A00(this, valueAnimator);
                float fA004 = AbstractC22361AkM.A00(valueAnimator);
                FbLinearLayout fbLinearLayout = c667330b5.A0R;
                if (fbLinearLayout != null) {
                    fbLinearLayout.setX(fA004 - (fbLinearLayout.getWidth() / 2));
                    return;
                }
                return;
            case 11:
                C24750yX.A0G(valueAnimator, 0);
                float fA005 = AbstractC22361AkM.A00(valueAnimator);
                LithoView lithoView3 = ((C667330b) this.A00).A0B;
                if (lithoView3 != null) {
                    lithoView3.setRotation(fA005);
                    return;
                }
                return;
            case 12:
            case 15:
            case 16:
            case 22:
            default:
                objA0n = A00(this, valueAnimator);
                Object animatedValue5 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                ((C45441zC) objA0n).A00(animatedValue5);
                return;
            case 13:
                ((Drawable) this.A00).invalidateSelf();
                return;
            case 14:
                objA0n = AbstractC22352AkD.A0n(A00(this, valueAnimator));
                Object animatedValue52 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue52, "null cannot be cast to non-null type kotlin.Float");
                ((C45441zC) objA0n).A00(animatedValue52);
                return;
            case 18:
                CircularProgressView circularProgressView2 = (CircularProgressView) A00(this, valueAnimator);
                circularProgressView2.A03 = AbstractC22361AkM.A00(valueAnimator);
                circularProgressView2.invalidate();
                return;
            case 19:
                circularProgressView = (CircularProgressView) A00(this, valueAnimator);
                circularProgressView.A02 = 270.0f + AbstractC22361AkM.A00(valueAnimator);
                circularProgressView.postInvalidate();
                return;
            case 20:
                C24750yX.A0G(valueAnimator, 0);
                float fA006 = AbstractC22361AkM.A00(valueAnimator);
                circularProgressView = (CircularProgressView) this.A00;
                circularProgressView.A01 = fA006 * circularProgressView.A0B;
                circularProgressView.postInvalidate();
                return;
            case 21:
                ProgressTextView progressTextView = (ProgressTextView) A00(this, valueAnimator);
                Object animatedValue6 = valueAnimator.getAnimatedValue();
                C24750yX.A0K(animatedValue6, "null cannot be cast to non-null type kotlin.Int");
                progressTextView.A00 = AnonymousClass001.A01(animatedValue6);
                progressTextView.setText(progressTextView.getContext().getResources().getString(2132023019, AnonymousClass001.A1Z(progressTextView.A00)));
                return;
            case 23:
                ((C2JG) A00(this, valueAnimator)).A05(new C43986Kod(valueAnimator, 18));
                return;
            case 24:
                C24750yX.A0G(valueAnimator, 0);
                animatedValue = valueAnimator.getAnimatedValue();
                str = "null cannot be cast to non-null type kotlin.Int";
                C24750yX.A0K(animatedValue, str);
                AbstractC22352AkD.A1U(this.A00, animatedValue);
                return;
        }
    }

    public C22808As2(Object obj, int i) {
        this.f1015$t = i;
        this.A00 = obj;
    }
}
