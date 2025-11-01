package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class JES {
    public static final IFB A00(EJK ejk, EKZ ekz, InterfaceC36408HRi interfaceC36408HRi, boolean z) {
        int intValue;
        ImmutableList immutableListA1K;
        String strA0m;
        String strA0u = AbstractC36438HSt.A0u(ejk, 1634460456);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HT4 ht4A0J = C18N.A0J(ejk, C58462jc.class, -979805852, -1956241102);
        if (ht4A0J != null) {
            C58462jc c58462jcA0K = C18N.A0K(ht4A0J, 1029794459, 644604954);
            if (c58462jcA0K != null && (immutableListA1K = c58462jcA0K.A1K(96356950, 1677546810)) != null) {
                Iterator<E> it = immutableListA1K.iterator();
                while (it.hasNext()) {
                    HT4 ht4 = (HT4) AbstractC93734aB.A0V(it).A0T(C58462jc.class, -1843958545);
                    if (ht4 != null && (strA0m = ht4.A0m()) != null) {
                        arrayListA0t.add(C18N.A0a(strA0m));
                    }
                }
            }
            intValue = ht4A0J.getIntValue(-2077151615);
        } else {
            intValue = 0;
        }
        return new IFB(ekz, ejk.getBooleanValue(-558343180) ? C0RG.A01 : C0RG.A00, strA0u, ht4A0J != null ? ht4A0J.A0m() : null, interfaceC36408HRi != null ? ((EIG) interfaceC36408HRi).A01.A0G : null, arrayListA0t, intValue, false, z, ht4A0J != null ? ht4A0J.getBooleanValue(-464089615) : false);
    }
}
