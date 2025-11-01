package p000X;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public abstract class THR {
    public long A08() {
        return 1000L;
    }

    public U96 A09() {
        return null;
    }

    public UE0 A0A() {
        return AbstractC57750SuY.A00;
    }

    public InterfaceC09530Lf A0B() {
        return ((Recomposer) this).A0H;
    }

    public void A0C() {
    }

    public void A0D() {
    }

    public void A0E(InterfaceC10960Sg interfaceC10960Sg) {
    }

    public void A0F(InterfaceC10960Sg interfaceC10960Sg) {
    }

    public void A0G(InterfaceC60165UBv interfaceC60165UBv) {
        InterfaceC89104Dm interfaceC89104DmA01;
        Recomposer recomposer = (Recomposer) this;
        synchronized (recomposer.A0A) {
            C59779TxW c59779TxW = recomposer.A08;
            if (c59779TxW.A0F(interfaceC60165UBv)) {
                interfaceC89104DmA01 = null;
            } else {
                c59779TxW.A0E(interfaceC60165UBv);
                interfaceC89104DmA01 = Recomposer.A01(recomposer);
            }
        }
        if (interfaceC89104DmA01 != null) {
            interfaceC89104DmA01.resumeWith(C0Es.A00);
        }
    }

    public void A0H(InterfaceC60165UBv interfaceC60165UBv) {
        Recomposer recomposer = (Recomposer) this;
        synchronized (recomposer.A0A) {
            Set linkedHashSet = recomposer.A0G;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                recomposer.A0G = linkedHashSet;
            }
            linkedHashSet.add(interfaceC60165UBv);
        }
    }

    public void A0I(InterfaceC60165UBv interfaceC60165UBv) {
        Recomposer recomposer = (Recomposer) this;
        synchronized (recomposer.A0A) {
            if (recomposer.A0C.remove(interfaceC60165UBv)) {
                recomposer.A0D = null;
            }
            recomposer.A08.A0G(interfaceC60165UBv);
            recomposer.A0E.remove(interfaceC60165UBv);
        }
    }

    public void A0J(InterfaceC60165UBv interfaceC60165UBv, Function2 function2) {
        C0WC c0wc;
        SUM sum;
        boolean z;
        Recomposer recomposer = (Recomposer) this;
        C58604TZc c58604TZc = (C58604TZc) interfaceC60165UBv;
        C11000Sk c11000Sk = c58604TZc.A06;
        boolean z2 = c11000Sk.A0X;
        Object obj = recomposer.A0A;
        synchronized (obj) {
            c0wc = recomposer.A0L;
            SUM sum2 = (SUM) c0wc.getValue();
            sum = SUM.A07;
            z = sum2.compareTo(sum) > 0 ? !Recomposer.A00(recomposer).contains(interfaceC60165UBv) : true;
        }
        try {
            S5M s5mA00 = TUt.A00(C59831TyN.A00(interfaceC60165UBv, 33), new C59830TyM(interfaceC60165UBv, (Object) null, 17));
            try {
                C58531TMa c58531TMa = TWG.A05;
                Snapshot snapshotA00 = C58531TMa.A00(c58531TMa, s5mA00);
                try {
                    synchronized (c58604TZc.A0A) {
                        C58604TZc.A01(c58604TZc);
                        C42121sv c42121sv = c58604TZc.A01;
                        c58604TZc.A01 = AbstractC56237Ryl.A03();
                        try {
                            if (c11000Sk.A0K.A00.A02 != 0) {
                                AbstractC11020Sm.A0H("Expected applyChanges() to have been called");
                                throw C0RU.createAndThrow();
                            }
                            try {
                                C11000Sk.A0h(c42121sv, c11000Sk, function2);
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            c58604TZc.A01 = c42121sv;
                            throw th2;
                        }
                    }
                    synchronized (obj) {
                        if (((SUM) c0wc.getValue()).compareTo(sum) > 0 && !Recomposer.A00(recomposer).contains(interfaceC60165UBv)) {
                            recomposer.A0C.add(interfaceC60165UBv);
                            recomposer.A0D = null;
                        }
                    }
                    if (!z2) {
                        TWG.A00().A0D();
                    }
                    try {
                        synchronized (recomposer.A0A) {
                            List list = recomposer.A0F;
                            if (0 < list.size()) {
                                list.get(0);
                                throw AnonymousClass001.A0R("getComposition$runtime");
                            }
                        }
                        try {
                            interfaceC60165UBv.A90();
                            interfaceC60165UBv.A98();
                            if (z2) {
                                return;
                            }
                            TWG.A00().A0D();
                        } catch (Throwable th3) {
                            Recomposer.A03(null, recomposer, th3);
                        }
                    } catch (Throwable th4) {
                        Recomposer.A03(interfaceC60165UBv, recomposer, th4);
                    }
                } catch (Throwable th5) {
                    try {
                        Set set = c58604TZc.A0B;
                        if (set.isEmpty()) {
                            throw th5;
                        }
                        C58611TZk c58611TZk = c58604TZc.A09;
                        try {
                            c58611TZk.A03(c11000Sk.A0x(), set);
                            c58611TZk.A01();
                            c58611TZk.A00();
                            throw th5;
                        } catch (Throwable th6) {
                            c58611TZk.A00();
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        try {
                            c58604TZc.A3a();
                            throw th7;
                        } finally {
                            c58531TMa.A02(snapshotA00);
                        }
                    }
                }
            } finally {
                Recomposer.A04(s5mA00);
            }
        } catch (Throwable th8) {
            if (z) {
                synchronized (obj) {
                }
            }
            Recomposer.A03(interfaceC60165UBv, recomposer, th8);
        }
    }

    public void A0K(Set set) {
    }

    public boolean A0L() {
        return AnonymousClass001.A1U(Recomposer.A0P.get());
    }

    public boolean A0M() {
        return false;
    }

    public boolean A0N() {
        return false;
    }
}
