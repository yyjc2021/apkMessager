package p000X;

import android.animation.Animator;
import android.widget.ImageView;
import com.facebook.gif.AnimatedImagePlayButtonView;

/* renamed from: X.Ifn */
/* loaded from: classes8.dex */
public final class C39076Ifn extends AbstractC36501HVv {

    /* renamed from: $t */
    public final int f2264$t;
    public final Object A00;

    public C39076Ifn(Object obj, int i) {
        this.f2264$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        JXW jxwA0S;
        ImageView imageView;
        switch (this.f2264$t) {
            case 1:
                AnimatedImagePlayButtonView animatedImagePlayButtonView = (AnimatedImagePlayButtonView) this.A00;
                jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView);
                imageView = animatedImagePlayButtonView.A03;
                break;
            case 2:
                AnimatedImagePlayButtonView animatedImagePlayButtonView2 = (AnimatedImagePlayButtonView) this.A00;
                AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A00(animatedImagePlayButtonView2.A03);
                AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A00(animatedImagePlayButtonView2.A04);
                jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView2);
                imageView = animatedImagePlayButtonView2.A02;
                break;
            default:
                super.onAnimationCancel(animator);
                return;
        }
        jxwA0S.A00(imageView);
    }

    @Override // p000X.AbstractC36501HVv, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        JXW jxwA0S;
        ImageView imageView;
        switch (this.f2264$t) {
            case 1:
                AnimatedImagePlayButtonView animatedImagePlayButtonView = (AnimatedImagePlayButtonView) this.A00;
                jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView);
                imageView = animatedImagePlayButtonView.A03;
                break;
            case 2:
                AnimatedImagePlayButtonView animatedImagePlayButtonView2 = (AnimatedImagePlayButtonView) this.A00;
                AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A01(animatedImagePlayButtonView2.A03);
                AbstractC36440HSv.A0S(animatedImagePlayButtonView2).A01(animatedImagePlayButtonView2.A04);
                jxwA0S = AbstractC36440HSv.A0S(animatedImagePlayButtonView2);
                imageView = animatedImagePlayButtonView2.A02;
                break;
            default:
                super.onAnimationStart(animator);
                return;
        }
        jxwA0S.A01(imageView);
    }
}
