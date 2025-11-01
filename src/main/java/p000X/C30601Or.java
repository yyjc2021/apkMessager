package p000X;

import java.util.Set;

/* renamed from: X.1Or */
/* loaded from: classes2.dex */
public final class C30601Or {
    public final Set A00 = C272118f.A02(34);

    public void A00(InterfaceC93174Yd interfaceC93174Yd) {
        C02M.A05("GraphQLDefaultParameters.applyRuntimeDefaultParameters", 285694453);
        try {
            for (InterfaceC89814Gv interfaceC89814Gv : this.A00) {
                if (interfaceC89814Gv != null) {
                    C4GG it = interfaceC89814Gv.B4L().iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        ((C84783ws) interfaceC93174Yd).A05(interfaceC89814Gv.B4M(str), str);
                    }
                }
            }
            C02M.A00(-1390771794);
        } catch (Throwable th) {
            C02M.A00(-2139025826);
            throw th;
        }
    }
}
