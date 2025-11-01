package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.3nh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C80063nh extends C0L1 implements Function0 {
    public final /* synthetic */ C03G $currentState;
    public final /* synthetic */ C0BN $isDispatching;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80063nh(C0BN c0bn, C03G c03g) {
        super(0, C08560Fw.class, "getState", "createStore$getState(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;)Ljava/lang/Object;", 0);
        this.$isDispatching = c0bn;
        this.$currentState = c03g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0BN c0bn = this.$isDispatching;
        C03G c03g = this.$currentState;
        if (c0bn.element) {
            throw AnonymousClass001.A0P("You may not call store.getState() while the reducer is executing.\nThe reducer has already received the state as an argument.\nPass it down from the top reducer instead of reading it from the \nstore.\nYou may be accessing getState while dispatching from another\nthread.  Try createThreadSafeStore().\nhttps://reduxkotlin.org/introduction/threading");
        }
        return c03g.element;
    }
}
