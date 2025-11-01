package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl4 */
/* loaded from: classes8.dex */
public final class C43782Kl4 extends C0RQ implements Function1 {
    public final /* synthetic */ float $filmstripStartPaddingPx;
    public final /* synthetic */ int $filmstripWidth;
    public final /* synthetic */ C2JG $playHeadPositionPx$delegate;
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ C2JG $scrollViewOffset$delegate;
    public final /* synthetic */ IRM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43782Kl4(C2JG c2jg, C2JG c2jg2, IRM irm, float f, float f2, int i) {
        super(1);
        this.$filmstripStartPaddingPx = f;
        this.$playPausePaddingPx = f2;
        this.$filmstripWidth = i;
        this.this$0 = irm;
        this.$scrollViewOffset$delegate = c2jg;
        this.$playHeadPositionPx$delegate = c2jg2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AbstractC41456Jhw.A00(this.$playHeadPositionPx$delegate, Float.valueOf(((C18N.A00(obj) - this.$filmstripStartPaddingPx) - this.$playPausePaddingPx) + AbstractC36440HSv.A0d(this.$scrollViewOffset$delegate).intValue()));
        this.this$0.A08.invoke(Float.valueOf(AbstractC066207a.A01(AbstractC36440HSv.A0d(this.$playHeadPositionPx$delegate).floatValue() / this.$filmstripWidth, 0.0f, 1.0f)));
        return C0Es.A00;
    }
}
