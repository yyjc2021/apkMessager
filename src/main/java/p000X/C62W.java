package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.62W */
/* loaded from: classes4.dex */
public final class C62W extends C0RQ implements Function0 {
    public final /* synthetic */ C1075453g $animatorSet;
    public final /* synthetic */ C2JG $emojiIndex;
    public final /* synthetic */ int $emojiIndexValue;
    public final /* synthetic */ C45441zC $scale;
    public final /* synthetic */ C62S this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62W(C45441zC c45441zC, C1075453g c1075453g, C2JG c2jg, C62S c62s, int i) {
        super(0);
        this.this$0 = c62s;
        this.$animatorSet = c1075453g;
        this.$scale = c45441zC;
        this.$emojiIndex = c2jg;
        this.$emojiIndexValue = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C62S c62s = this.this$0;
        C1075453g c1075453g = this.$animatorSet;
        C45441zC c45441zC = this.$scale;
        C2JG c2jg = this.$emojiIndex;
        List list = c62s.A00;
        int size = list != null ? list.size() : this.$emojiIndexValue;
        AbstractC42311tU.A00();
        Animator animator = (Animator) c1075453g.A00;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new HW4(size, 1, c2jg));
        if (((Number) c2jg.A00()).intValue() == 0 || ((Number) c2jg.A00()).intValue() == size - 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(((Number) c2jg.A00()).intValue() == 0 ? 3000L : 7000L);
            valueAnimatorOfFloat.addUpdateListener(new C36460HTz(c45441zC, 8));
            animatorSet.playTogether(valueAnimatorOfFloat);
        } else {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(150L);
            valueAnimatorOfFloat2.setInterpolator(new OvershootInterpolator());
            AbstractC93744aC.A13(valueAnimatorOfFloat2, c45441zC, 6);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat3.setStartDelay(1000L);
            valueAnimatorOfFloat3.setDuration(150L);
            valueAnimatorOfFloat3.setInterpolator(new AccelerateInterpolator());
            AbstractC93744aC.A13(valueAnimatorOfFloat3, c45441zC, 7);
            animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        }
        C0ID.A00(animatorSet);
        c1075453g.A01(animatorSet);
        return new C2JO(new C186638qM(this.$animatorSet, 21));
    }
}
