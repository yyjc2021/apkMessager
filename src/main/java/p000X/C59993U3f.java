package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3f, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59993U3f extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $color;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ Float $progress;
    public final /* synthetic */ EnumC56749SUj $size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59993U3f(UCC ucc, EnumC56749SUj enumC56749SUj, Float f, int i, int i2, long j) {
        super(2);
        this.$modifier = ucc;
        this.$color = j;
        this.$progress = f;
        this.$size = enumC56749SUj;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        UCC ucc = this.$modifier;
        long j = this.$color;
        TI0.A01(interfaceC10960SgA0R, ucc, this.$size, this.$progress, AbstractC58458THb.A00(this.$$changed), this.$$default, j);
        return C0Es.A00;
    }
}
