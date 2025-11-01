package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11390Ud {
    public static final Object A00(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        Object objInvoke;
        Object objA00 = AbstractC42751uE.A00(obj2, interfaceC09530Lf);
        try {
            C11340Tx c11340Tx = new C11340Tx();
            c11340Tx.A00 = interfaceC09350Kg;
            c11340Tx.A01 = interfaceC09530Lf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (function2 instanceof AbstractC09620Lt) {
                C07260Aa.A04(function2, 2);
                objInvoke = function2.invoke(obj, c11340Tx);
            } else {
                objInvoke = C0AV.A00(obj, c11340Tx, function2);
            }
            return objInvoke;
        } finally {
            AbstractC42751uE.A02(objA00, interfaceC09530Lf);
        }
    }
}
