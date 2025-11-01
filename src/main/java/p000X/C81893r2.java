package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.3r2 */
/* loaded from: classes3.dex */
public final class C81893r2 extends C0RQ implements Function0 {
    public final /* synthetic */ C49632Go $context;
    public final /* synthetic */ int $heightSpec;
    public final /* synthetic */ C2H3 $layoutResult;
    public final /* synthetic */ C03G $result;
    public final /* synthetic */ int $widthSpec;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C81893r2(C2H3 c2h3, C49632Go c49632Go, C03G c03g, int i, int i2) {
        super(0);
        this.$result = c03g;
        this.$context = c49632Go;
        this.$widthSpec = i;
        this.$heightSpec = i2;
        this.$layoutResult = c2h3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.$result.element = C49642Gp.A03(this.$layoutResult, this.$context, this.$widthSpec, this.$heightSpec);
        return C0Es.A00;
    }
}
