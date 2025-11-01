package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29109DnI extends C0RQ implements Function0 {
    public final /* synthetic */ int $itemGap;
    public final /* synthetic */ int $itemWidth;
    public final /* synthetic */ float $ratio;
    public final /* synthetic */ int $ringStrokeGap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29109DnI(float f, int i, int i2, int i3) {
        super(0);
        this.$itemWidth = i;
        this.$ringStrokeGap = i2;
        this.$ratio = f;
        this.$itemGap = i3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        int i = this.$itemWidth;
        int i2 = this.$ringStrokeGap;
        int i3 = (int) (((i + ((i2 + i2) * 2)) * this.$ratio) + this.$itemGap);
        C25644Bzw c25644Bzw = new C25644Bzw();
        c25644Bzw.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25644Bzw;
    }
}
