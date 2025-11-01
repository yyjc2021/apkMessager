package p000X;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2C2 */
/* loaded from: classes2.dex */
public abstract class C2C2 {
    public static final Object A00(C4AO c4ao, InterfaceC09350Kg interfaceC09350Kg) {
        C4BV c2c7;
        C24750yX.A0G(c4ao, 0);
        C2C3 c2c3 = new C2C3(c4ao);
        if (c2c3.isDone()) {
            try {
                Object objA00 = C1FZ.A00(c2c3);
                C2C4 c2c4 = new C2C4();
                c2c4.A0U(objA00);
                c2c7 = c2c4;
            } catch (CancellationException e) {
                C4BV c2c42 = new C2C4();
                c2c42.ADv(e);
                c2c7 = c2c42;
            } catch (ExecutionException e2) {
                C2C4 c2c43 = new C2C4();
                Throwable cause = e2.getCause();
                C24750yX.A0F(cause);
                c2c43.AH8(cause);
                c2c7 = c2c43;
            }
        } else {
            C2C4 c2c44 = new C2C4();
            C1E6.A0E(new C63782um(c2c44, 5), c2c3, C1E5.A01);
            c2c44.BUu(new C63702uW(c2c3, 2));
            c2c7 = new C4BV() { // from class: X.2C7
                public C2C7() {
                }

                @Override // p000X.InterfaceC880948m
                public InterfaceC88414Aa AAS(AbstractC879847y abstractC879847y) {
                    return ecd.AAS(abstractC879847y);
                }

                @Override // p000X.C4BV
                public Object AAi(InterfaceC09350Kg interfaceC09350Kg2) {
                    return ecd.AAi(interfaceC09350Kg2);
                }

                @Override // p000X.InterfaceC880948m, p000X.C4CZ
                public void ADv(CancellationException cancellationException) {
                    ecd.ADv(cancellationException);
                }

                @Override // p000X.InterfaceC880948m
                public CancellationException Adu() {
                    return ecd.Adu();
                }

                @Override // p000X.C4BV
                public Object AfG() {
                    return ecd.AfG();
                }

                @Override // p000X.InterfaceC880948m
                public InterfaceC76093eU BUu(Function1 function1) {
                    return ecd.BUu(function1);
                }

                @Override // p000X.InterfaceC880948m
                public InterfaceC76093eU BUv(Function1 function1, boolean z, boolean z2) {
                    return ecd.BUv(function1, z, z2);
                }

                @Override // p000X.InterfaceC880948m
                public boolean BV1() {
                    return ecd.BV1();
                }

                @Override // p000X.InterfaceC880948m
                public boolean BVw() {
                    return ecd.BVw();
                }

                @Override // p000X.InterfaceC880948m
                public Object Bcs(InterfaceC09350Kg interfaceC09350Kg2) {
                    return ecd.Bcs(interfaceC09350Kg2);
                }

                @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
                public Object fold(Object obj, Function2 function2) {
                    return ecd.fold(obj, function2);
                }

                @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
                public C0LZ get(C0LO c0lo) {
                    return ecd.get(c0lo);
                }

                @Override // p000X.C0LZ
                public C0LO getKey() {
                    return ecd.getKey();
                }

                @Override // p000X.InterfaceC880948m
                public boolean isCancelled() {
                    return ecd.isCancelled();
                }

                @Override // p000X.C0LZ, p000X.InterfaceC09530Lf
                public InterfaceC09530Lf minusKey(C0LO c0lo) {
                    return ecd.minusKey(c0lo);
                }

                @Override // p000X.InterfaceC09530Lf
                public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
                    return ecd.plus(interfaceC09530Lf);
                }

                @Override // p000X.InterfaceC880948m
                public boolean start() {
                    return ecd.start();
                }
            };
        }
        return c2c7.AAi(interfaceC09350Kg);
    }
}
