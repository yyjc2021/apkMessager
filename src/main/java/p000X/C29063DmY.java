package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DmY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C29063DmY extends C0L1 implements Function0 {
    public final /* synthetic */ Function0 $boundsProvider;
    public final /* synthetic */ InterfaceC60153UAx $childCoordinates;
    public final /* synthetic */ C56419S5n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29063DmY(C56419S5n c56419S5n, InterfaceC60153UAx interfaceC60153UAx, Function0 function0) {
        super(0, C08560Fw.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.this$0 = c56419S5n;
        this.$childCoordinates = interfaceC60153UAx;
        this.$boundsProvider = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return C56419S5n.A00(this.this$0, this.$childCoordinates, this.$boundsProvider);
    }
}
