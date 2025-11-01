package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public abstract class CZV {
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        ECC ecc = (ECC) interfaceC09350Kg.getContext().get(ECC.A00);
        if (ecc != null) {
            return ecc.DLs(interfaceC09350Kg, function1);
        }
        throw AnonymousClass001.A0P("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }
}
