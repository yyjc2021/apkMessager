package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CancellationException;

/* renamed from: X.1uW */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC42901uW {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC880948m interfaceC880948m) {
        interfaceC880948m.ADv(null);
        Object objBcs = interfaceC880948m.Bcs(interfaceC09350Kg);
        return objBcs != C0AY.A02 ? C0Es.A00 : objBcs;
    }

    public static final InterfaceC76093eU A01(InterfaceC880948m interfaceC880948m, C4MX c4mx, boolean z) {
        if (interfaceC880948m instanceof AbstractC879847y) {
            return ((AbstractC879847y) interfaceC880948m).A0I(c4mx, z);
        }
        return interfaceC880948m.BUv(new C74793bs(c4mx), c4mx.A07(), z);
    }

    @NeverInline
    public static final InterfaceC880948m A02(InterfaceC09530Lf interfaceC09530Lf) {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00);
        if (interfaceC880948m != null) {
            return interfaceC880948m;
        }
        throw C18P.A0d(interfaceC09530Lf, "Current context doesn't contain Job in it: ", AnonymousClass001.A0k());
    }

    @NeverInline
    public static final void A03(CancellationException cancellationException, InterfaceC09530Lf interfaceC09530Lf) {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00);
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(cancellationException);
        }
    }

    public static final boolean A04(InterfaceC09530Lf interfaceC09530Lf) {
        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) interfaceC09530Lf.get(InterfaceC880948m.A00);
        if (interfaceC880948m != null) {
            return interfaceC880948m.BV1();
        }
        return true;
    }
}
