package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.8nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C185188nN extends C0RQ implements Function3 {
    public final /* synthetic */ Function1 $composedChain;
    public final /* synthetic */ int $instanceId;
    public final /* synthetic */ C80003nb $perfLogger;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C185188nN(C80003nb c80003nb, Function1 function1, int i) {
        super(3);
        this.$perfLogger = c80003nb;
        this.$instanceId = i;
        this.$composedChain = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj2, 1);
        C24750yX.A0G(obj3, 2);
        C80003nb c80003nb = this.$perfLogger;
        if (c80003nb != null) {
            c80003nb.A00.markerPoint(16267571, this.$instanceId, "middleware_chain_start");
        }
        Object objInvoke = ((Function1) this.$composedChain.invoke(obj2)).invoke(obj3);
        C80003nb c80003nb2 = this.$perfLogger;
        if (c80003nb2 != null) {
            c80003nb2.A00.markerPoint(16267571, this.$instanceId, "middleware_chain_end");
        }
        return objInvoke;
    }
}
