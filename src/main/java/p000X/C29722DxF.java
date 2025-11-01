package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DxF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29722DxF extends C0RQ implements Function1 {
    public final /* synthetic */ long $dwellTimeMs;
    public final /* synthetic */ int $maxCoveragePct;
    public final /* synthetic */ int $maxVisiblePct;
    public final /* synthetic */ C23908BQl $viewModel;
    public final /* synthetic */ C22710AqA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29722DxF(C22710AqA c22710AqA, C23908BQl c23908BQl, int i, int i2, long j) {
        super(1);
        this.this$0 = c22710AqA;
        this.$viewModel = c23908BQl;
        this.$dwellTimeMs = j;
        this.$maxVisiblePct = i;
        this.$maxCoveragePct = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
        C22710AqA.A04(c56332fOA0F, null, this.$viewModel, this.$maxVisiblePct, this.$maxCoveragePct, this.$dwellTimeMs);
        return c56332fOA0F;
    }
}
