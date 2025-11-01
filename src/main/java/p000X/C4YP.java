package p000X;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.4YP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4YP extends C0RQ implements Function0 {
    public final /* synthetic */ C03G $currentListeners;
    public final /* synthetic */ C0BN $isDispatching;
    public final /* synthetic */ C0BN $isSubscribed;
    public final /* synthetic */ Function0 $listener;
    public final /* synthetic */ C03G $nextListeners;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4YP(Function0 function0, C0BN c0bn, C0BN c0bn2, C03G c03g, C03G c03g2) {
        super(0);
        this.$isSubscribed = c0bn;
        this.$isDispatching = c0bn2;
        this.$nextListeners = c03g;
        this.$listener = function0;
        this.$currentListeners = c03g2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C0BN c0bn = this.$isSubscribed;
        if (this.$isDispatching.element) {
            throw AnonymousClass001.A0P("You may not unsubscribe from a store listener while the reducer\nis executing. See \nhttps://www.reduxkotlin.org/api/store#subscribelistener-storesubscriber\nfor more details.");
        }
        c0bn.element = false;
        C03G c03g = this.$nextListeners;
        C03G c03g2 = this.$currentListeners;
        Object obj = c03g.element;
        Object obj2 = c03g2.element;
        if (obj == obj2) {
            c03g.element = AbstractC12100Xa.A0g((Collection) obj2);
        }
        ((List) this.$nextListeners.element).remove(((List) this.$nextListeners.element).indexOf(this.$listener));
        return C0Es.A00;
    }
}
