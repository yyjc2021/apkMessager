package p000X;

import com.facebook.rsys.state.gen.State;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186798qd extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f463$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186798qd(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(1);
        this.f463$t = i;
        this.A06 = obj;
        this.A05 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A02 = obj5;
        this.A04 = obj6;
        this.A00 = obj7;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f463$t != 0) {
            AnonymousClass706 anonymousClass706 = (AnonymousClass706) obj;
            C24750yX.A0G(anonymousClass706, 0);
            C5W3 c5w3 = C5W3.A0I;
            Object obj2 = this.A06;
            Object obj3 = this.A05;
            anonymousClass706.A05(c5w3, new C22435AlZ(5, obj2, this.A01, this.A00, this.A03, this.A02, this.A04, obj3));
        } else {
            C189608wU c189608wU = (C189608wU) obj;
            C24750yX.A0G(c189608wU, 0);
            ((Function1) this.A05).invoke(c189608wU);
            C02M.A05("SubscriptionInitializerV3.selectModel", -210679257);
            try {
                C02M.A05("SubscriptionInitializerV3.selectModel", -2022450272);
                try {
                    c189608wU.A04.put(State.class, null);
                    C02M.A00(-476936656);
                    C02M.A00(-383627665);
                    final Function1 function1 = (Function1) this.A00;
                    final C80113nm c80113nm = (C80113nm) this.A03;
                    final AtomicReference atomicReference = (AtomicReference) this.A01;
                    final C03G c03g = (C03G) this.A06;
                    final C03G c03g2 = (C03G) this.A04;
                    final Function1 function12 = (Function1) this.A02;
                    C8US c8us = new C8US() { // from class: X.8mj
                        @Override // p000X.C8US
                        public final void BUh(C80023nd c80023nd) {
                            C24750yX.A0G(c80023nd, 0);
                            if (((Boolean) function1.invoke(c80023nd)).booleanValue()) {
                                AtomicReference atomicReference2 = atomicReference;
                                C03G c03g3 = c03g;
                                C03G c03g4 = c03g2;
                                AbstractC184828mf.A01(new C184838mg(c80113nm), atomicReference2, function12, c03g3, c03g4);
                            }
                            State state = (State) c80023nd.A00(State.class);
                            if (state == null || state.callState != 0) {
                                return;
                            }
                            AtomicReference atomicReference3 = atomicReference;
                            C03G c03g5 = c03g;
                            C03G c03g6 = c03g2;
                            AbstractC184828mf.A01(new AbstractC1927697e() { // from class: X.9Tq
                            }, atomicReference3, function12, c03g5, c03g6);
                        }
                    };
                    if (c189608wU.A00 != null) {
                        throw AbstractC165607oQ.A10();
                    }
                    c189608wU.A00 = c8us;
                } catch (Throwable th) {
                    C02M.A00(-1985256689);
                    throw th;
                }
            } catch (Throwable th2) {
                C02M.A00(1528245712);
                throw th2;
            }
        }
        return C0Es.A00;
    }
}
