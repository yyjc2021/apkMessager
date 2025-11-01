package p000X;

import com.facebook.rsys.state.gen.State;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.BiFunction;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191268zP extends C0RQ implements Function1 {
    public static final C191268zP A00 = new C191268zP();

    public C191268zP() {
        super(1);
    }

    public static /* synthetic */ void A00(AbstractC191508zu abstractC191508zu, Integer num, InterfaceC44594KzE interfaceC44594KzE, int i) {
        State stateA00;
        boolean z = false;
        if ((i & 2) != 0) {
            AbstractC186988qx abstractC186988qx = ((C80023nd) interfaceC44594KzE.getState()).A00;
            num = (abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null) ? null : Integer.valueOf(stateA00.callState);
        }
        Object objA00 = abstractC191508zu;
        if ((i & 4) != 0) {
            C24750yX.A0K(interfaceC44594KzE, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStore");
            HTN htn = (HTN) interfaceC44594KzE;
            C24750yX.A0G(htn, 0);
            objA00 = AbstractC165607oQ.A0u(htn).A00(AbstractC191508zu.class);
        }
        if ((i & 8) != 0) {
            C24750yX.A0K(interfaceC44594KzE, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStore");
            z = C8CO.A01(AbstractC165607oQ.A0u((HTN) interfaceC44594KzE)).A01;
        }
        if (z) {
            return;
        }
        if (objA00 == null || (objA00 instanceof C8BR) || (objA00 instanceof C8BQ)) {
            if (num == null || num.intValue() == 0) {
                C78333kU c78333kU = C78333kU.A00;
                c78333kU.A03("PostCallMiddleware", "Call UI hidden and call state inactive. Finalizing store.");
                if (interfaceC44594KzE == null) {
                    C24750yX.A0K(interfaceC44594KzE, "null cannot be cast to non-null type com.facebook.rp.platform.statemanagement.RpStore");
                    throw C0RU.createAndThrow();
                }
                final String str = ((C80113nm) interfaceC44594KzE).A04;
                C80113nm c80113nm = AbstractC79973nY.A02;
                C24750yX.A0G(str, 0);
                c78333kU.A03("RpStores", AbstractC10760Rg.A0Z("finalizeStore for localCallId: ", str));
                AbstractC1917091m.A00().execute(new Runnable() { // from class: X.93l
                    public static final String __redex_internal_original_name = "RpStores$finalizeStore$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Executor executorA0E = C273418w.A0E(((C80153nq) C273418w.A0D(AbstractC80143np.A00)).A01);
                        if (executorA0E == null) {
                            C24750yX.A0F(executorA0E);
                        }
                        final String str2 = str;
                        executorA0E.execute(new Runnable() { // from class: X.93m
                            public static final String __redex_internal_original_name = "RpStores$finalizeStore$1$1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1 function1;
                                C0BN c0bn = new C0BN();
                                ConcurrentHashMap concurrentHashMap = AbstractC79973nY.A05;
                                String str3 = str2;
                                C80113nm c80113nm2 = (C80113nm) concurrentHashMap.get(str3);
                                final C22461Am1 c22461Am1 = new C22461Am1(c0bn, 18);
                                concurrentHashMap.compute(str3, new BiFunction() { // from class: X.989
                                    @Override // java.util.function.BiFunction
                                    public final /* synthetic */ Object apply(Object obj, Object obj2) {
                                        return c22461Am1.invoke(obj, obj2);
                                    }
                                });
                                if (c0bn.element) {
                                    AbstractC79973nY.A03(c80113nm2, null);
                                }
                                if (C24750yX.areEqual(c80113nm2, AbstractC79973nY.A02)) {
                                    C78333kU.A02("RpStores", AbstractC10760Rg.A0Z("Accessing an RpStore after the Call has ended & UI is finished. localCallId=", str3));
                                }
                                if (c80113nm2 == null || (function1 = c80113nm2.A00) == null) {
                                    return;
                                }
                                function1.invoke(C185178nM.A00);
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        return new C187868si(obj, 4);
    }
}
