package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5DD */
/* loaded from: classes4.dex */
public final class C5DD {
    public ImmutableMap A00;

    public static void A00(Set set) {
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC163597ki interfaceC163597ki = (InterfaceC163597ki) it.next();
            Class clsBH9 = interfaceC163597ki.BH9();
            if (c0snA0A.contains(clsBH9)) {
                throw C18O.A0T("%s specifies a duplicate item type %s", new Object[]{interfaceC163597ki, clsBH9});
            }
            c0snA0A.add(clsBH9);
        }
    }
}
