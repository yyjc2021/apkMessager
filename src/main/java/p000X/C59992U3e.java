package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3e */
/* loaded from: classes11.dex */
public final class C59992U3e extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $tileIndex;
    public final /* synthetic */ float $tileMargin;
    public final /* synthetic */ float $tileOffset;
    public final /* synthetic */ float $tileSize;
    public final /* synthetic */ C53512a1 $tileViewParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59992U3e(C53512a1 c53512a1, float f, float f2, float f3, int i, int i2) {
        super(2);
        this.$tileViewParams = c53512a1;
        this.$tileSize = f;
        this.$tileOffset = f2;
        this.$tileMargin = f3;
        this.$tileIndex = i;
        this.$$changed = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TNk.A02(AbstractC56224RyX.A0R(obj, obj2), this.$tileViewParams, this.$tileSize, this.$tileOffset, this.$tileMargin, this.$tileIndex, AbstractC58458THb.A00(this.$$changed));
        return C0Es.A00;
    }
}
