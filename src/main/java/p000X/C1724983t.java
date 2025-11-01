package p000X;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.83t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1724983t {
    public final Map A01 = new C06A(0);
    public C0K4 A00 = AnonymousClass016.A01(C83u.A00);

    public final void A00(Set set, Function0 function0) {
        C24750yX.A0G(set, 0);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A01, new C186528qB(function0, 37));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Map map = this.A01;
            if (map.get(str) != null) {
                throw AbstractC10760Rg.A04("Duplicate CTA type: ", str);
            }
            map.put(str, c0k4A00);
        }
    }
}
