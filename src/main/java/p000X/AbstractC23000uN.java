package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;

/* renamed from: X.0uN */
/* loaded from: classes.dex */
public abstract class AbstractC23000uN {
    public static InterfaceC22950uI A00;

    public static InterfaceC22950uI A00() {
        InterfaceC22950uI interfaceC22950uI = A00;
        if (interfaceC22950uI != null) {
            return interfaceC22950uI;
        }
        C22960uJ c22960uJ = new C22960uJ();
        A00 = c22960uJ;
        return c22960uJ;
    }

    @NeverInline
    public static InterfaceC22950uI A01(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj, obj2);
        return A00();
    }

    @NeverInline
    public static InterfaceC22950uI A02(String str, String str2, Throwable th) {
        C18960nH.A0I(str, str2, th);
        return A00();
    }
}
