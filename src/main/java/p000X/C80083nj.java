package p000X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C80083nj extends C0L1 implements Function1 {
    public final /* synthetic */ C03G $currentListeners;
    public final /* synthetic */ C0BN $isDispatching;
    public final /* synthetic */ C03G $nextListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80083nj(C0BN c0bn, C03G c03g, C03G c03g2) {
        super(1, C08560Fw.class, "subscribe", "createStore$subscribe(Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;", 0);
        this.$isDispatching = c0bn;
        this.$nextListeners = c03g;
        this.$currentListeners = c03g2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0 = (Function0) obj;
        C24750yX.A0G(function0, 0);
        C0BN c0bn = this.$isDispatching;
        C03G c03g = this.$nextListeners;
        C03G c03g2 = this.$currentListeners;
        if (c0bn.element) {
            throw AnonymousClass001.A0P("You may not call store.subscribe() while the reducer is executing.\nIf you would like to be notified after the store has been updated, \nsubscribe from a component and invoke store.getState() in the \ncallback to access the latest state. See \nhttps://www.reduxkotlin.org/api/store#subscribelistener-storesubscriber\nfor more details.\nYou may be seeing this due accessing the store from multiplethreads.\nTry createThreadSafeStore()\nhttps://reduxkotlin.org/introduction/threading");
        }
        C0BN c0bn2 = new C0BN();
        c0bn2.element = true;
        Object objA0g = c03g.element;
        Object obj2 = c03g2.element;
        if (objA0g == obj2) {
            objA0g = AbstractC12100Xa.A0g((Collection) obj2);
            c03g.element = objA0g;
        }
        ((List) objA0g).add(function0);
        return new C4YP(function0, c0bn2, c0bn, c03g, c03g2);
    }
}
