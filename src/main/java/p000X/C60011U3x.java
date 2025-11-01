package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3x, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60011U3x extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $color;
    public final /* synthetic */ float $height;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ InterfaceC60085U7f $shape;
    public final /* synthetic */ C58557TRx $tmp1_rcvr;
    public final /* synthetic */ float $verticalPadding;
    public final /* synthetic */ float $width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60011U3x(UCC ucc, InterfaceC60085U7f interfaceC60085U7f, C58557TRx c58557TRx, float f, float f2, float f3, int i, int i2, long j) {
        super(2);
        this.$tmp1_rcvr = c58557TRx;
        this.$modifier = ucc;
        this.$color = j;
        this.$verticalPadding = f;
        this.$width = f2;
        this.$height = f3;
        this.$shape = interfaceC60085U7f;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C58557TRx c58557TRx = this.$tmp1_rcvr;
        UCC ucc = this.$modifier;
        long j = this.$color;
        c58557TRx.A01(interfaceC10960SgA0R, ucc, this.$shape, this.$verticalPadding, this.$width, this.$height, AbstractC58458THb.A00(this.$$changed), this.$$default, j);
        return C0Es.A00;
    }
}
