package p000X;

import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3Y extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $overflownBy;
    public final /* synthetic */ float $tileMargin;
    public final /* synthetic */ float $tileOffset;
    public final /* synthetic */ float $tileSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3Y(float f, float f2, float f3, int i, int i2) {
        super(2);
        this.$overflownBy = i;
        this.$tileSize = f;
        this.$tileOffset = f2;
        this.$tileMargin = f3;
        this.$$changed = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TNk.A00(AbstractC56224RyX.A0R(obj, obj2), this.$tileSize, this.$tileOffset, this.$tileMargin, this.$overflownBy, AbstractC58458THb.A00(this.$$changed));
        return C0Es.A00;
    }
}
