package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0w5 */
/* loaded from: classes.dex */
public final class C0w5 {
    public static C23500vC A01(List list, InterfaceC09180Jh interfaceC09180Jh) {
        C24750yX.A0G(list, 2);
        C23500vC c23500vC = new C23500vC();
        c23500vC.A02 = interfaceC09180Jh;
        c23500vC.A01 = list;
        c23500vC.A03 = null;
        c23500vC.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23500vC;
    }

    public static String A00(C0RP c0rp) {
        String string = c0rp.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
