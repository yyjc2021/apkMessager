package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Kl3 */
/* loaded from: classes8.dex */
public final class C43781Kl3 extends C0RQ implements Function1 {
    public final /* synthetic */ float $filmstripStartPaddingPx;
    public final /* synthetic */ float $handleWidthInPx;
    public final /* synthetic */ Function1 $onDragToggled;
    public final /* synthetic */ Function1 $onLeftHandleUpdate;
    public final /* synthetic */ float $playPausePaddingPx;
    public final /* synthetic */ C2JG $rightHandlePositionPx$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43781Kl3(C2JG c2jg, Function1 function1, Function1 function12, float f, float f2, float f3) {
        super(1);
        this.$playPausePaddingPx = f;
        this.$filmstripStartPaddingPx = f2;
        this.$handleWidthInPx = f3;
        this.$onDragToggled = function1;
        this.$onLeftHandleUpdate = function12;
        this.$rightHandlePositionPx$delegate = c2jg;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C112665Pu c112665Pu = (C112665Pu) obj;
        C24750yX.A0G(c112665Pu, 0);
        float f = this.$playPausePaddingPx + this.$filmstripStartPaddingPx;
        return Boolean.valueOf(JHG.A00(c112665Pu, this.$onDragToggled, this.$onLeftHandleUpdate, f, (f + AbstractC36440HSv.A0d(this.$rightHandlePositionPx$delegate).floatValue()) - (this.$handleWidthInPx * 3.0f)));
    }
}
