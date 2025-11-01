package p000X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4M extends C0RQ implements Function2 {
    public final /* synthetic */ boolean $animate;
    public final /* synthetic */ float $extent;
    public final /* synthetic */ C2JG $isWaveformScrolling;
    public final /* synthetic */ C120855mo $lazyCollectionController;
    public final /* synthetic */ float $range;
    public final /* synthetic */ RecyclerView $recyclerView;
    public final /* synthetic */ C2JG $shouldRestart;
    public final /* synthetic */ C2JG $startingTimeMs;
    public final /* synthetic */ C1075453g $startingTimeMsRef;
    public final /* synthetic */ C27547CxE $timelineController;
    public final /* synthetic */ C25224Bsb this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4M(RecyclerView recyclerView, C1075453g c1075453g, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C120855mo c120855mo, C25224Bsb c25224Bsb, C27547CxE c27547CxE, float f, float f2, boolean z) {
        super(2);
        this.$animate = z;
        this.$isWaveformScrolling = c2jg;
        this.$recyclerView = recyclerView;
        this.$range = f;
        this.$extent = f2;
        this.$timelineController = c27547CxE;
        this.$lazyCollectionController = c120855mo;
        this.this$0 = c25224Bsb;
        this.$startingTimeMsRef = c1075453g;
        this.$startingTimeMs = c2jg2;
        this.$shouldRestart = c2jg3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        RecyclerView recyclerViewA02;
        float fA00 = C18N.A00(obj);
        boolean zA1U = AnonymousClass001.A1U(obj2);
        if (this.$animate) {
            AbstractC22355AkG.A1P(this.$isWaveformScrolling, !zA1U);
        }
        float fComputeHorizontalScrollOffset = this.$recyclerView.computeHorizontalScrollOffset();
        float f = (this.$range - this.$extent) * fA00;
        C27547CxE c27547CxE = this.$timelineController;
        int i = (int) ((f / (c27547CxE.A03 - c27547CxE.A02)) - fComputeHorizontalScrollOffset);
        C873844v c873844v = this.$lazyCollectionController.A00;
        if (c873844v != null && (recyclerViewA02 = c873844v.A02()) != null) {
            recyclerViewA02.scrollBy(i, 0);
        }
        long jRint = (long) Math.rint(fA00 / this.$timelineController.A04);
        C1075453g c1075453g = this.$startingTimeMsRef;
        C2JG c2jg = this.$startingTimeMs;
        C2JG c2jg2 = this.$shouldRestart;
        if (jRint != AnonymousClass001.A07(AbstractC22352AkD.A0m(c1075453g))) {
            Long lValueOf = Long.valueOf(jRint);
            c1075453g.A01(lValueOf);
            c2jg.A03(lValueOf);
            c2jg2.A01();
        }
        return C0Es.A00;
    }
}
