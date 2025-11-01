package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U42 extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ float $circleDiameter;
    public final /* synthetic */ long $color;
    public final /* synthetic */ SU9 $countdownDirection;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ float $progress;
    public final /* synthetic */ float $strokeWidth;
    public final /* synthetic */ long $unfilledColor;
    public final /* synthetic */ boolean $unfilledColorEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U42(UCC ucc, SU9 su9, float f, float f2, float f3, int i, int i2, long j, long j2, boolean z) {
        super(2);
        this.$progress = f;
        this.$modifier = ucc;
        this.$color = j;
        this.$unfilledColorEnabled = z;
        this.$unfilledColor = j2;
        this.$strokeWidth = f2;
        this.$circleDiameter = f3;
        this.$countdownDirection = su9;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        float f = this.$progress;
        UCC ucc = this.$modifier;
        long j = this.$color;
        boolean z = this.$unfilledColorEnabled;
        long j2 = this.$unfilledColor;
        TUK.A02(interfaceC10960SgA0R, ucc, this.$countdownDirection, f, this.$strokeWidth, this.$circleDiameter, AbstractC58458THb.A00(this.$$changed), this.$$default, j, j2, z);
        return C0Es.A00;
    }
}
