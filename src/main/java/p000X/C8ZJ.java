package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8ZJ */
/* loaded from: classes5.dex */
public final class C8ZJ {
    public final Set A00 = new LinkedHashSet();
    public final Map A02 = new LinkedHashMap();
    public final Set A01 = new LinkedHashSet();

    @NeverInline
    public final void A00(InterfaceC22139AgP interfaceC22139AgP, String str) {
        C24750yX.A0I(str, interfaceC22139AgP);
        Map map = this.A02;
        Object objA1B = map.get(str);
        if (objA1B == null) {
            objA1B = AbstractC165607oQ.A1B();
            map.put(str, objA1B);
        }
        ((Set) objA1B).add(interfaceC22139AgP);
    }

    @NeverInline
    public final void A01(InterfaceC22139AgP interfaceC22139AgP, String str) {
        C24750yX.A0I(str, interfaceC22139AgP);
        Set set = (Set) this.A02.get(str);
        if (set != null) {
            set.remove(interfaceC22139AgP);
        }
    }

    public final boolean A02(String str) {
        C24750yX.A0G(str, 0);
        if (this.A01.contains(str)) {
            Map map = this.A02;
            Set set = (Set) map.get(str);
            if (set != null) {
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC22139AgP) it.next()).BaO()) {
                            return false;
                        }
                    }
                }
                Set set2 = (Set) map.get(str);
                if (set2 != null) {
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC22139AgP) it2.next()).run();
                    }
                }
                this.A00.remove(str);
                return true;
            }
        } else {
            this.A00.add(str);
        }
        return false;
    }
}
