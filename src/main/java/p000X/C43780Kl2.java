package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl2 */
/* loaded from: classes8.dex */
public final class C43780Kl2 extends C0RQ implements Function1 {
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ C2JG $leftHandlePositionPx$delegate;
    public final /* synthetic */ Function1 $onPlayHeadDragToggled;
    public final /* synthetic */ Function1 $onPlayHeadUpdate;
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ C2JG $rightHandlePositionPx$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43780Kl2(C2JG c2jg, C2JG c2jg2, Function1 function1, Function1 function12, float f, float f2) {
        super(1);
        this.$handleWidthInPx = f;
        this.$playPausePaddingPx = f2;
        this.$onPlayHeadDragToggled = function1;
        this.$onPlayHeadUpdate = function12;
        this.$leftHandlePositionPx$delegate = c2jg;
        this.$rightHandlePositionPx$delegate = c2jg2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C112665Pu c112665Pu = (C112665Pu) obj;
        C24750yX.A0G(c112665Pu, 0);
        return Boolean.valueOf(JHG.A00(c112665Pu, this.$onPlayHeadDragToggled, this.$onPlayHeadUpdate, AbstractC36440HSv.A0d(this.$leftHandlePositionPx$delegate).floatValue() + this.$handleWidthInPx + this.$playPausePaddingPx, (AbstractC36440HSv.A0d(this.$rightHandlePositionPx$delegate).floatValue() - (this.$handleWidthInPx / 2.0f)) + this.$playPausePaddingPx));
    }
}
