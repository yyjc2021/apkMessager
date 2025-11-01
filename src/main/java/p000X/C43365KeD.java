package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KeD */
/* loaded from: classes8.dex */
public final class C43365KeD extends C0RQ implements Function0 {
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ int $screenWidthPx;
    public final /* synthetic */ IRM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43365KeD(IRM irm, float f, int i) {
        super(0);
        this.$screenWidthPx = i;
        this.$playPausePaddingPx = f;
        this.this$0 = irm;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Float.valueOf((this.$screenWidthPx - this.$playPausePaddingPx) * this.this$0.A00);
    }
}
