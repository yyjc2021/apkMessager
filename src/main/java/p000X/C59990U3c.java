package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3c */
/* loaded from: classes11.dex */
public final class C59990U3c extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $color;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ float $strokeWidth;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59990U3c(UCC ucc, float f, int i, int i2, long j) {
        super(2);
        this.$modifier = ucc;
        this.$color = j;
        this.$strokeWidth = f;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TUK.A01(AbstractC56224RyX.A0R(obj, obj2), this.$modifier, this.$strokeWidth, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$color);
        return C0Es.A00;
    }
}
