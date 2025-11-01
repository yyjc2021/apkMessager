package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.3nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C80093nk extends C0L1 implements Function1 {
    public final /* synthetic */ C03G $currentListeners;
    public final /* synthetic */ C03G $currentReducer;
    public final /* synthetic */ C03G $currentState;
    public final /* synthetic */ C0BN $isDispatching;
    public final /* synthetic */ C03G $nextListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80093nk(C0BN c0bn, C03G c03g, C03G c03g2, C03G c03g3, C03G c03g4) {
        super(1, C08560Fw.class, "replaceReducer", "createStore$replaceReducer(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function2;)V", 0);
        this.$currentReducer = c03g;
        this.$isDispatching = c0bn;
        this.$currentState = c03g2;
        this.$nextListeners = c03g3;
        this.$currentListeners = c03g4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        C03G c03g = this.$currentReducer;
        C0BN c0bn = this.$isDispatching;
        C03G c03g2 = this.$currentState;
        C03G c03g3 = this.$nextListeners;
        C03G c03g4 = this.$currentListeners;
        c03g.element = obj;
        AbstractC80033ne.A01(C4V8.A00, c0bn, c03g2, c03g, c03g3, c03g4);
        return C0Es.A00;
    }
}
