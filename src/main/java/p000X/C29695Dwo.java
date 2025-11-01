package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwo */
/* loaded from: classes6.dex */
public final class C29695Dwo extends C0RQ implements Function1 {
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C24739Bke this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29695Dwo(C479229a c479229a, C24739Bke c24739Bke) {
        super(1);
        this.this$0 = c24739Bke;
        this.$this_render = c479229a;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4b5 c4b5 = (C4b5) obj;
        C24750yX.A0G(c4b5, 0);
        if (this.this$0.A02.A01 == FKT.A03) {
            View viewA00 = c4b5.A00();
            C273418w c273418wA00 = C273318u.A00(82756);
            C24739Bke c24739Bke = this.this$0;
            if (c24739Bke.A07) {
                AbstractC22354AkF.A1Y(c24739Bke.A02, c24739Bke.A05, !c24739Bke.A06);
            } else {
                c24739Bke.A04.invoke(c24739Bke.A02.A05);
            }
            C479229a c479229a = this.$this_render;
            viewA00.setPivotX(viewA00.getWidth() / 2.0f);
            viewA00.setPivotY(viewA00.getHeight() / 2.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewA00, "scaleX", 1.0f, 0.9f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewA00, "scaleY", 1.0f, 0.9f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewA00, "scaleX", 0.9f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewA00, "scaleY", 0.9f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(100L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet2.setDuration(150L);
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            animatorSet3.addListener(new C23008AvM(c273418wA00, c479229a, 0));
            C0ID.A00(animatorSet3);
        }
        return C0Es.A00;
    }
}
