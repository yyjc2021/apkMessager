package p000X;

import android.view.Choreographer;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public final class AWo extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f839$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AWo(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f839$t = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        switch (this.f839$t) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            default:
                i = 4;
                break;
        }
        return new AWo(i, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) obj2;
        switch (this.f839$t) {
            case 1:
                if (interfaceC09350Kg != null) {
                    interfaceC09350Kg.getContext();
                }
                C0Es c0Es = C0Es.A00;
                C0AX.A01(c0Es);
                return c0Es;
            case 2:
                ((AWo) create(obj, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
                throw null;
            default:
                return ((AWo) create(obj, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f839$t) {
            case 0:
                C0AX.A01(obj);
                return Choreographer.getInstance();
            case 1:
                C0AX.A01(obj);
                break;
            case 2:
                C0AX.A01(obj);
                throw new Throwable();
            case 3:
                C0AX.A01(obj);
                InterfaceC56097Rvm interfaceC56097RvmA00 = C53832Qgx.A00();
                if (interfaceC56097RvmA00 != null) {
                    return interfaceC56097RvmA00.AlJ();
                }
                return null;
            default:
                C0AX.A01(obj);
                C53832Qgx.A01();
                break;
        }
        return C0Es.A00;
    }
}
