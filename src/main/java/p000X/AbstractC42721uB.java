package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.1uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42721uB {
    public static final void A00(Object obj, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        try {
            AbstractC42741uD.A00(C0Es.A00, C0AV.A02(C0AV.A01(obj, interfaceC09350Kg, function2)));
        } catch (Throwable th) {
            interfaceC09350Kg.resumeWith(new C0AK(th));
            throw th;
        }
    }
}
