package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl9 */
/* loaded from: classes8.dex */
public final class C43787Kl9 extends C0RQ implements Function1 {
    public final /* synthetic */ float $filmstripStartPaddingPx;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ C2JG $leftHandlePositionPx$delegate;
    public final /* synthetic */ float $maxSelectionWindowWidthPx;
    public final /* synthetic */ Function1 $onDragToggled;
    public final /* synthetic */ Function1 $onRightHandleUpdate;
    public final /* synthetic */ float $playPausePaddingPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43787Kl9(C2JG c2jg, Function1 function1, Function1 function12, float f, float f2, float f3, float f4) {
        super(1);
        this.$playPausePaddingPx = f;
        this.$filmstripStartPaddingPx = f2;
        this.$handleWidthInPx = f3;
        this.$maxSelectionWindowWidthPx = f4;
        this.$onDragToggled = function1;
        this.$onRightHandleUpdate = function12;
        this.$leftHandlePositionPx$delegate = c2jg;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C112665Pu c112665Pu = (C112665Pu) obj;
        C24750yX.A0G(c112665Pu, 0);
        return Boolean.valueOf(JHG.A00(c112665Pu, this.$onDragToggled, this.$onRightHandleUpdate, this.$playPausePaddingPx + this.$filmstripStartPaddingPx + this.$handleWidthInPx + AbstractC36440HSv.A0d(this.$leftHandlePositionPx$delegate).floatValue(), this.$filmstripStartPaddingPx + this.$playPausePaddingPx + this.$maxSelectionWindowWidthPx));
    }
}
