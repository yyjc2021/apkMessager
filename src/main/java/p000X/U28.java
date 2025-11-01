package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U28 extends C0RQ implements Function1 {
    public final /* synthetic */ long $color;
    public final /* synthetic */ SU9 $countdownDirection;
    public final /* synthetic */ float $progress;
    public final /* synthetic */ C56429S6c $stroke;
    public final /* synthetic */ long $unfilledColor;
    public final /* synthetic */ boolean $unfilledColorEnabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U28(C56429S6c c56429S6c, SU9 su9, float f, long j, long j2, boolean z) {
        super(1);
        this.$countdownDirection = su9;
        this.$progress = f;
        this.$unfilledColorEnabled = z;
        this.$unfilledColor = j;
        this.$stroke = c56429S6c;
        this.$color = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        float f;
        InterfaceC60177UCh interfaceC60177UCh = (InterfaceC60177UCh) obj;
        C24750yX.A0G(interfaceC60177UCh, 0);
        int iOrdinal = this.$countdownDirection.ordinal();
        if (iOrdinal == 1) {
            f = this.$progress;
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            f = -this.$progress;
        }
        float f2 = f * 360.0f;
        if (this.$unfilledColorEnabled) {
            TUK.A03(interfaceC60177UCh, this.$stroke, 270.0f, 360.0f, this.$unfilledColor);
        }
        TUK.A03(interfaceC60177UCh, this.$stroke, 270.0f, f2, this.$color);
        return C0Es.A00;
    }
}
