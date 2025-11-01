package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.3ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C80073ni extends C0L1 implements Function1 {
    public final /* synthetic */ C03G $currentListeners;
    public final /* synthetic */ C03G $currentReducer;
    public final /* synthetic */ C03G $currentState;
    public final /* synthetic */ C0BN $isDispatching;
    public final /* synthetic */ C03G $nextListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80073ni(C0BN c0bn, C03G c03g, C03G c03g2, C03G c03g3, C03G c03g4) {
        super(1, C08560Fw.class, "dispatch", "createStore$dispatch(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        this.$isDispatching = c0bn;
        this.$currentState = c03g;
        this.$currentReducer = c03g2;
        this.$nextListeners = c03g3;
        this.$currentListeners = c03g4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        AbstractC80033ne.A01(obj, this.$isDispatching, this.$currentState, this.$currentReducer, this.$nextListeners, this.$currentListeners);
        return obj;
    }
}
