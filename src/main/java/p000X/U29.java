package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U29 extends C0RQ implements Function1 {
    public final /* synthetic */ U7V $baseRotation$delegate;
    public final /* synthetic */ long $color;
    public final /* synthetic */ U7V $currentRotation$delegate;
    public final /* synthetic */ U7V $endAngle$delegate;
    public final /* synthetic */ U7V $startAngle$delegate;
    public final /* synthetic */ C56429S6c $stroke;
    public final /* synthetic */ float $strokeWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U29(U7V u7v, U7V u7v2, U7V u7v3, U7V u7v4, C56429S6c c56429S6c, float f, long j) {
        super(1);
        this.$strokeWidth = f;
        this.$color = j;
        this.$stroke = c56429S6c;
        this.$currentRotation$delegate = u7v;
        this.$endAngle$delegate = u7v2;
        this.$startAngle$delegate = u7v3;
        this.$baseRotation$delegate = u7v4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC60177UCh interfaceC60177UCh = (InterfaceC60177UCh) obj;
        C24750yX.A0G(interfaceC60177UCh, 0);
        U7V u7v = this.$currentRotation$delegate;
        TYO tyo = TUK.A04;
        float fA01 = AbstractC165607oQ.A01(C18N.A00(this.$endAngle$delegate.getValue()), C18N.A00(this.$startAngle$delegate.getValue()));
        TUK.A03(interfaceC60177UCh, this.$stroke, C18N.A00(this.$startAngle$delegate.getValue()) + (((AnonymousClass001.A01(u7v.getValue()) * 216.0f) % 360.0f) - 90.0f) + C18N.A00(this.$baseRotation$delegate.getValue()) + (((this.$strokeWidth / (40.0f / 2.0f)) * 57.29578f) / 2.0f), Math.max(fA01, 0.1f), this.$color);
        return C0Es.A00;
    }
}
