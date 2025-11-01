package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1u7 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC42681u7 {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf, Function2 function2) throws Throwable {
        InterfaceC09530Lf context = interfaceC09350Kg.getContext();
        InterfaceC09530Lf interfaceC09530LfA00 = AbstractC42691u8.A00(context, interfaceC09530Lf);
        AbstractC42861uR.A00(interfaceC09530LfA00);
        if (interfaceC09530LfA00 == context) {
            C42841uO c42841uO = new C42841uO(interfaceC09350Kg, interfaceC09530LfA00);
            return AbstractC42851uP.A00(c42841uO, function2, c42841uO);
        }
        C0AP c0ap = C17K.A00;
        if (C24750yX.areEqual(interfaceC09530LfA00.get(c0ap), context.get(c0ap))) {
            C42871uS c42871uS = new C42871uS(interfaceC09350Kg, interfaceC09530LfA00);
            InterfaceC09530Lf interfaceC09530Lf2 = ((AbstractC63412tu) c42871uS).A00;
            Object objA00 = AbstractC42751uE.A00(null, interfaceC09530Lf2);
            try {
                return AbstractC42851uP.A00(c42871uS, function2, c42871uS);
            } finally {
                AbstractC42751uE.A02(objA00, interfaceC09530Lf2);
            }
        }
        C76853hY c76853hY = new C76853hY(interfaceC09350Kg, interfaceC09530LfA00);
        AbstractC42721uB.A00(c76853hY, c76853hY, function2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C76853hY.A00;
        do {
            int i = atomicIntegerFieldUpdater.get(c76853hY);
            if (i != 0) {
                if (i != 2) {
                    throw AnonymousClass001.A0P("Already suspended");
                }
                Object objA002 = AbstractC42461tk.A00(AbstractC879847y.A01.get(c76853hY));
                if (objA002 instanceof C42821uL) {
                    throw ((C42821uL) objA002).A00;
                }
                return objA002;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(c76853hY, 0, 1));
        return C0AY.A02;
    }

    public static final C122715q4 A01(Integer num, InterfaceC09530Lf interfaceC09530Lf, final Function2 function2, C4D0 c4d0) {
        final InterfaceC09530Lf interfaceC09530LfA02 = AbstractC42691u8.A02(interfaceC09530Lf, c4d0);
        C122715q4 c122715q4 = num == C0RG.A01 ? new C122715q4(interfaceC09530LfA02, function2) { // from class: X.3ci
            public final InterfaceC09350Kg A00;

            {
                this.A00 = C0AV.A01(this, this, function2);
            }

            @Override // p000X.AbstractC879847y
            public void A0K() {
                try {
                    AbstractC42741uD.A00(C0Es.A00, C0AV.A02(this.A00));
                } catch (Throwable th) {
                    resumeWith(new C0AK(th));
                    throw th;
                }
            }
        } : new C122715q4(interfaceC09530LfA02, true);
        c122715q4.A0X(num, c122715q4, function2);
        return c122715q4;
    }

    @NeverInline
    public static /* synthetic */ C42701u9 A02(Integer num, InterfaceC09530Lf interfaceC09530Lf, Function2 function2, C4D0 c4d0, int i) {
        if ((i & 1) != 0) {
            interfaceC09530Lf = C0AR.A00;
        }
        if ((i & 2) != 0) {
            num = C0RG.A00;
        }
        InterfaceC09530Lf interfaceC09530LfA02 = AbstractC42691u8.A02(interfaceC09530Lf, c4d0);
        C42701u9 c75253cj = num == C0RG.A01 ? new C75253cj(interfaceC09530LfA02, function2) : new C42701u9(interfaceC09530LfA02, true);
        c75253cj.A0X(num, c75253cj, function2);
        return c75253cj;
    }
}
