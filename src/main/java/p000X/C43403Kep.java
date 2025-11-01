package p000X;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kep */
/* loaded from: classes8.dex */
public final class C43403Kep extends C0RQ implements Function0 {
    public final /* synthetic */ C45441zC $currentAlpha;
    public final /* synthetic */ C45441zC $currentTranslationY;
    public final /* synthetic */ C1075453g $fadeInAnimator;
    public final /* synthetic */ C1075453g $fadeOutAnimator;
    public final /* synthetic */ Handler $handler;
    public final /* synthetic */ int $hintHeightTranslation;
    public final /* synthetic */ C45441zC $nextAlpha;
    public final /* synthetic */ C2JG $nextHintIndex;
    public final /* synthetic */ C45441zC $nextTranslationY;
    public final /* synthetic */ AnimatorListenerAdapter $translationOnAnimationEndListener;
    public final /* synthetic */ C1075453g $translationYAnimator;
    public final /* synthetic */ C38519IOm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43403Kep(AnimatorListenerAdapter animatorListenerAdapter, Handler handler, C45441zC c45441zC, C45441zC c45441zC2, C45441zC c45441zC3, C45441zC c45441zC4, C1075453g c1075453g, C1075453g c1075453g2, C1075453g c1075453g3, C2JG c2jg, C38519IOm c38519IOm, int i) {
        super(0);
        this.$currentAlpha = c45441zC;
        this.$nextAlpha = c45441zC2;
        this.$nextHintIndex = c2jg;
        this.$handler = handler;
        this.this$0 = c38519IOm;
        this.$translationYAnimator = c1075453g;
        this.$nextTranslationY = c45441zC3;
        this.$currentTranslationY = c45441zC4;
        this.$hintHeightTranslation = i;
        this.$translationOnAnimationEndListener = animatorListenerAdapter;
        this.$fadeInAnimator = c1075453g2;
        this.$fadeOutAnimator = c1075453g3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC22354AkF.A1M(this.$currentAlpha, 1.0f);
        AbstractC22354AkF.A1M(this.$nextAlpha, 0.0f);
        this.$nextHintIndex.A05(new C22405Al5(this.this$0, 45));
        Handler handler = this.$handler;
        C38519IOm c38519IOm = this.this$0;
        C1075453g c1075453g = this.$translationYAnimator;
        C45441zC c45441zC = this.$nextTranslationY;
        C45441zC c45441zC2 = this.$currentTranslationY;
        int i = this.$hintHeightTranslation;
        AnimatorListenerAdapter animatorListenerAdapter = this.$translationOnAnimationEndListener;
        C1075453g c1075453g2 = this.$fadeInAnimator;
        handler.postDelayed(new RunnableC43173KaH(animatorListenerAdapter, c45441zC, c45441zC2, this.$nextAlpha, this.$currentAlpha, c1075453g, c1075453g2, this.$fadeOutAnimator, c38519IOm, i), 3000L);
        return AbstractC22352AkD.A0K(new C187248rS(this.$handler, 17));
    }
}
