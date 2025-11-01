package p000X;

import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Rzj */
/* loaded from: classes11.dex */
public abstract class AbstractC56291Rzj {
    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(UAb uAb) throws Throwable {
        Object objCall;
        AbstractC56291Rzj abstractC56291Rzj;
        UAb c56288Rzg;
        UAb uAb2;
        InterfaceC60122U8z interfaceC60122U8zA03;
        if (uAb == null) {
            throw AnonymousClass001.A0R("observer is null");
        }
        try {
            if (this instanceof CallableC56301Rzt) {
                CallableC56301Rzt callableC56301Rzt = (CallableC56301Rzt) this;
                C56302Rzu c56302Rzu = new C56302Rzu(uAb);
                uAb.CXY(c56302Rzu);
                if (c56302Rzu.get() != 4) {
                    try {
                        Object objCall2 = callableC56301Rzt.A00.call();
                        if (objCall2 == null) {
                            throw AnonymousClass001.A0R("Callable returned null");
                        }
                        int i = c56302Rzu.get();
                        if ((i & 54) == 0) {
                            uAb2 = c56302Rzu.downstream;
                            if (i == 8) {
                                c56302Rzu.value = objCall2;
                                c56302Rzu.lazySet(16);
                                objCall2 = null;
                            } else {
                                c56302Rzu.lazySet(2);
                            }
                            uAb2.CHa(objCall2);
                            if (c56302Rzu.get() != 4) {
                                uAb2.BwM();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC47457MiR.A00(th);
                        if (c56302Rzu.get() == 4) {
                            AbstractC57730SuB.A00(th);
                            return;
                        }
                        uAb.onError(th);
                        return;
                    }
                }
                return;
            }
            if (this instanceof C56283Rzb) {
                C56283Rzb c56283Rzb = (C56283Rzb) this;
                C56293Rzl c56293Rzl = new C56293Rzl(uAb);
                uAb.CXY(c56293Rzl);
                S01 s01 = c56283Rzb.A00;
                RunnableC56296Rzo runnableC56296Rzo = new RunnableC56296Rzo(c56293Rzl, c56283Rzb);
                if (s01 instanceof S0E) {
                    runnableC56296Rzo.run();
                    interfaceC60122U8zA03 = SYY.INSTANCE;
                } else {
                    interfaceC60122U8zA03 = s01.A03(runnableC56296Rzo, TimeUnit.NANOSECONDS);
                }
                EnumC56292Rzk.A00(interfaceC60122U8zA03, c56293Rzl);
                return;
            }
            if (!(this instanceof STT)) {
                try {
                    if (this instanceof C56305Rzx) {
                        Iterator it = ((C56305Rzx) this).A00.iterator();
                        if (it.hasNext()) {
                            C56300Rzs c56300Rzs = new C56300Rzs(uAb, it);
                            uAb.CXY(c56300Rzs);
                            if (c56300Rzs.A02) {
                                return;
                            }
                            while (!c56300Rzs.A05) {
                                try {
                                    Iterator it2 = c56300Rzs.A04;
                                    Object next = it2.next();
                                    if (next == null) {
                                        throw AnonymousClass001.A0R("The iterator returned a null value");
                                    }
                                    uAb2 = c56300Rzs.A03;
                                    uAb2.CHa(next);
                                    if (c56300Rzs.A05) {
                                        return;
                                    }
                                    try {
                                        if (!it2.hasNext()) {
                                            if (c56300Rzs.A05) {
                                                return;
                                            }
                                            uAb2.BwM();
                                            return;
                                        }
                                    } catch (Throwable th2) {
                                        AbstractC47457MiR.A00(th2);
                                        uAb2.onError(th2);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    AbstractC47457MiR.A00(th3);
                                    c56300Rzs.A03.onError(th3);
                                    return;
                                }
                            }
                            return;
                        }
                    } else if (this instanceof C56285Rzd) {
                        C56285Rzd c56285Rzd = (C56285Rzd) this;
                        abstractC56291Rzj = ((AbstractC56281RzZ) c56285Rzd).A00;
                        c56288Rzg = new C56288Rzg(uAb, c56285Rzd.A01, c56285Rzd.A00, c56285Rzd.A03, c56285Rzd.A02);
                    } else {
                        C56284Rzc c56284Rzc = (C56284Rzc) this;
                        AbstractC56291Rzj abstractC56291Rzj2 = ((AbstractC56281RzZ) c56284Rzc).A00;
                        U7B u7b = c56284Rzc.A01;
                        if (!(abstractC56291Rzj2 instanceof Callable)) {
                            Integer num = c56284Rzc.A02;
                            abstractC56291Rzj2.A00(num == C0RG.A00 ? new C56294Rzm(new C56290Rzi(uAb), u7b, c56284Rzc.A00) : new C59905Tze(uAb, u7b, c56284Rzc.A00, C18O.A1W(num, C0RG.A0C)));
                            return;
                        }
                        Object objCall3 = ((Callable) abstractC56291Rzj2).call();
                        if (objCall3 != null && (objCall = new CallableC56301Rzt(C0w1.A02("EligibilityEngine", new CallableC56303Rzv(objCall3, u7b, 2), 0)).call()) != null) {
                            RunnableC59907Tzg runnableC59907Tzg = new RunnableC59907Tzg(uAb, objCall);
                            uAb.CXY(runnableC59907Tzg);
                            runnableC59907Tzg.run();
                            return;
                        }
                    }
                    uAb.CXY(SYY.INSTANCE);
                    uAb.BwM();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    AbstractC47457MiR.A00(th);
                    uAb.CXY(SYY.INSTANCE);
                    uAb.onError(th);
                    return;
                }
            }
            abstractC56291Rzj = ((AbstractC56281RzZ) this).A00;
            c56288Rzg = new C56290Rzi(uAb);
            abstractC56291Rzj.A00(c56288Rzg);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th5) {
            AbstractC47457MiR.A00(th5);
            AbstractC57730SuB.A00(th5);
            NullPointerException nullPointerExceptionA0R = AnonymousClass001.A0R("Actually not, but can't throw other exceptions due to RS");
            nullPointerExceptionA0R.initCause(th5);
            throw nullPointerExceptionA0R;
        }
    }
}
