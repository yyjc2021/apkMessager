package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;

/* renamed from: X.4GW */
/* loaded from: classes3.dex */
public abstract class C4GW extends AbstractRunnableC89434Fc {
    public static final String __redex_internal_original_name = "DispatchedTask";
    public int A00;

    @NeverInline
    public final void A09(Throwable th) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Fatal exception in coroutines machinery for ");
        sbA0k.append(this);
        AbstractC47458MiS.A00(A0D().getContext(), new C4SR(AnonymousClass001.A0e(". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", sbA0k), th));
    }

    public abstract Object A0A();

    public Object A0B(Object obj) {
        return obj;
    }

    public Throwable A0C(Object obj) {
        C42821uL c42821uL;
        if (!(obj instanceof C42821uL) || (c42821uL = (C42821uL) obj) == null) {
            return null;
        }
        return c42821uL.A00;
    }

    public abstract InterfaceC09350Kg A0D();

    public void A0E(Throwable th) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC880948m interfaceC880948m;
        try {
            InterfaceC09350Kg interfaceC09350KgA0D = A0D();
            if (interfaceC09350KgA0D == null) {
                C24750yX.A0K(interfaceC09350KgA0D, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
                throw C0RU.createAndThrow();
            }
            C42731uC c42731uC = (C42731uC) interfaceC09350KgA0D;
            InterfaceC09350Kg interfaceC09350Kg = c42731uC.A02;
            Object obj = c42731uC.A01;
            InterfaceC09530Lf context = interfaceC09350Kg.getContext();
            Object objA00 = AbstractC42751uE.A00(obj, context);
            C0AO c0ao = AbstractC42751uE.A00;
            C42871uS c42871uSA03 = objA00 != c0ao ? AbstractC42691u8.A03(objA00, interfaceC09350Kg, context) : null;
            try {
                InterfaceC09530Lf context2 = interfaceC09350Kg.getContext();
                Object objA0A = A0A();
                Throwable thA0C = A0C(objA0A);
                if (thA0C == null) {
                    int i = this.A00;
                    if ((i != 1 && i != 2) || (interfaceC880948m = (InterfaceC880948m) context2.get(InterfaceC880948m.A00)) == null || interfaceC880948m.BV1()) {
                        interfaceC09350Kg.resumeWith(A0B(objA0A));
                    } else {
                        CancellationException cancellationExceptionAdu = interfaceC880948m.Adu();
                        A0E(cancellationExceptionAdu);
                        interfaceC09350Kg.resumeWith(C0AX.A00(cancellationExceptionAdu));
                    }
                } else {
                    interfaceC09350Kg.resumeWith(new C0AK(thA0C));
                }
                if ((c42871uSA03 == null || c42871uSA03.A0b()) && objA00 != c0ao) {
                    AbstractC42751uE.A02(objA00, context);
                }
            } catch (Throwable th) {
                if (c42871uSA03 == null || c42871uSA03.A0b()) {
                    AbstractC42751uE.A02(objA00, context);
                }
                throw th;
            }
        } catch (Throwable th2) {
            A09(th2);
        }
    }
}
