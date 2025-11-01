package p000X;

import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kem, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43400Kem extends C0RQ implements Function0 {
    public final /* synthetic */ C1075453g $animating;
    public final /* synthetic */ C2JG $firstText;
    public final /* synthetic */ C45441zC $firstTextTranslationY;
    public final /* synthetic */ C1075453g $lastUpdateTimestamp;
    public final /* synthetic */ C0Js $monotonicClock;
    public final /* synthetic */ C2JG $secondText;
    public final /* synthetic */ C45441zC $secondTextTranslationY;
    public final /* synthetic */ float $translationHeightPx;
    public final /* synthetic */ IOU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43400Kem(C0Js c0Js, C45441zC c45441zC, C45441zC c45441zC2, C1075453g c1075453g, C1075453g c1075453g2, C2JG c2jg, C2JG c2jg2, IOU iou, float f) {
        super(0);
        this.$translationHeightPx = f;
        this.$firstTextTranslationY = c45441zC;
        this.$secondTextTranslationY = c45441zC2;
        this.$animating = c1075453g;
        this.$lastUpdateTimestamp = c1075453g2;
        this.$monotonicClock = c0Js;
        this.$firstText = c2jg;
        this.$secondText = c2jg2;
        this.this$0 = iou;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        fArrA1Y[0] = this.$translationHeightPx;
        fArrA1Y[1] = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        C45441zC c45441zC = this.$firstTextTranslationY;
        C45441zC c45441zC2 = this.$secondTextTranslationY;
        float f = this.$translationHeightPx;
        C1075453g c1075453g = this.$animating;
        C1075453g c1075453g2 = this.$lastUpdateTimestamp;
        C0Js c0Js = this.$monotonicClock;
        C2JG c2jg = this.$firstText;
        C2JG c2jg2 = this.$secondText;
        IOU iou = this.this$0;
        AbstractC36437HSs.A1B(valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(750L);
        valueAnimatorOfFloat.addUpdateListener(new C42062Jun(c45441zC, c45441zC2, f));
        valueAnimatorOfFloat.addListener(new C37010Hh2(c0Js, c45441zC, c45441zC2, c1075453g, c1075453g2, c2jg, c2jg2, iou, f));
        return valueAnimatorOfFloat;
    }
}
