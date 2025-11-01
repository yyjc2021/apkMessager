package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5As */
/* loaded from: classes4.dex */
public final class C109235As {
    public ImmutableMap A00;

    public static void A00(Set set) {
        C0SN c0snA0A = AbstractC93744aC.A0A();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC163587kh interfaceC163587kh = (InterfaceC163587kh) it.next();
            Class clsBH9 = interfaceC163587kh.BH9();
            if (c0snA0A.contains(clsBH9)) {
                throw C18O.A0T("%s specifies a duplicate item type %s", new Object[]{interfaceC163587kh, clsBH9});
            }
            c0snA0A.add(clsBH9);
        }
    }
}
