package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5DV */
/* loaded from: classes4.dex */
public final class C5DV {
    public ImmutableMap A00;

    public static void A00(Set set) {
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC163607kj interfaceC163607kj = (InterfaceC163607kj) it.next();
            Class clsBH9 = interfaceC163607kj.BH9();
            if (c0snA0A.contains(clsBH9)) {
                throw C18O.A0T("%s specifies a duplicate item type %s", new Object[]{interfaceC163607kj, clsBH9});
            }
            c0snA0A.add(clsBH9);
        }
    }
}
