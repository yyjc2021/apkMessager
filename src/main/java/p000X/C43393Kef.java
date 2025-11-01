package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Kef */
/* loaded from: classes8.dex */
public final class C43393Kef extends C0RQ implements Function0 {
    public final /* synthetic */ long $frameWidth;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ C2JG $leftHandlePositionPx$delegate;
    public final /* synthetic */ C2JG $rightHandlePositionPx$delegate;
    public final /* synthetic */ C2JG $scrollViewOffset$delegate;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ IRM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43393Kef(C479229a c479229a, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, IRM irm, float f, long j) {
        super(0);
        this.this$0 = irm;
        this.$this_render = c479229a;
        this.$frameWidth = j;
        this.$handleWidthInPx = f;
        this.$rightHandlePositionPx$delegate = c2jg;
        this.$scrollViewOffset$delegate = c2jg2;
        this.$leftHandlePositionPx$delegate = c2jg3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Float f = this.this$0.A06;
        float fFloatValue = f != null ? f.floatValue() * r1.A0B.size() * AbstractC165617oR.A02(this.$this_render, this.$frameWidth) : 0.0f;
        float fFloatValue2 = (AbstractC36440HSv.A0d(this.$rightHandlePositionPx$delegate).floatValue() + AbstractC36440HSv.A0d(this.$scrollViewOffset$delegate).intValue()) - (this.$handleWidthInPx * 2.0f);
        float fFloatValue3 = AbstractC36440HSv.A0d(this.$leftHandlePositionPx$delegate).floatValue() + AbstractC36440HSv.A0d(this.$scrollViewOffset$delegate).intValue();
        if (fFloatValue3 > fFloatValue2) {
            fFloatValue3 = fFloatValue2;
        }
        return Float.valueOf(AbstractC066207a.A01(fFloatValue, fFloatValue3, fFloatValue2));
    }
}
