package p000X;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38621lj extends C4Ud implements Serializable {
    public static final long serialVersionUID = 1;
    public LinkedHashSet _registeredSubtypes;

    public static ArrayList A00(Class cls, Map map, Set set) {
        ArrayList arrayListA0v = AnonymousClass001.A0v(map.values());
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            set.remove(((C72683Vu) itA0u.next())._class);
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            if (cls2 != cls || !Modifier.isAbstract(cls2.getModifiers())) {
                arrayListA0v.add(new C72683Vu(cls2, null));
            }
        }
        return arrayListA0v;
    }

    public static void A01(AbstractC72713Vx abstractC72713Vx, AbstractC63372to abstractC63372to, C38381lL c38381lL, C72683Vu c72683Vu, C38621lj c38621lj, HashMap map) {
        String strA0q;
        if (c72683Vu._name == null && (strA0q = abstractC72713Vx.A0q(c38381lL)) != null) {
            c72683Vu = new C72683Vu(c72683Vu._class, strA0q);
        }
        C72683Vu c72683Vu2 = new C72683Vu(c72683Vu._class, null);
        if (map.containsKey(c72683Vu2)) {
            if (c72683Vu._name == null || ((C72683Vu) map.get(c72683Vu2))._name != null) {
                return;
            }
            map.put(c72683Vu2, c72683Vu);
            return;
        }
        map.put(c72683Vu2, c72683Vu);
        List<C72683Vu> listA0s = abstractC72713Vx.A0s(c38381lL);
        if (listA0s == null || listA0s.isEmpty()) {
            return;
        }
        for (C72683Vu c72683Vu3 : listA0s) {
            A01(abstractC72713Vx, abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu3._class), c72683Vu3, c38621lj, map);
        }
    }

    private void A02(AbstractC63372to abstractC63372to, C38381lL c38381lL, C72683Vu c72683Vu, Map map, Set set) {
        List<C72683Vu> listA0s;
        String strA0q;
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        if (c72683Vu._name == null && (strA0q = abstractC72713VxA02.A0q(c38381lL)) != null) {
            c72683Vu = new C72683Vu(c72683Vu._class, strA0q);
        }
        String str = c72683Vu._name;
        if (str != null) {
            map.put(str, c72683Vu);
        }
        if (!set.add(c72683Vu._class) || (listA0s = abstractC72713VxA02.A0s(c38381lL)) == null || listA0s.isEmpty()) {
            return;
        }
        for (C72683Vu c72683Vu2 : listA0s) {
            A02(abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu2._class), c72683Vu2, map, set);
        }
    }

    @Override // p000X.C4Ud
    public ArrayList A03(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        Class clsA05 = abstractC38111ku != null ? abstractC38111ku._class : abstractC65042x3.A05();
        HashMap mapA0w = AnonymousClass001.A0w();
        LinkedHashSet linkedHashSet = this._registeredSubtypes;
        if (linkedHashSet != null) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                C72683Vu c72683Vu = (C72683Vu) it.next();
                if (clsA05.isAssignableFrom(c72683Vu._class)) {
                    A01(abstractC72713VxA02, abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu._class), c72683Vu, this, mapA0w);
                }
            }
        }
        List<C72683Vu> listA0s = abstractC72713VxA02.A0s(abstractC65042x3);
        if (listA0s != null) {
            for (C72683Vu c72683Vu2 : listA0s) {
                A01(abstractC72713VxA02, abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu2._class), c72683Vu2, this, mapA0w);
            }
        }
        A01(abstractC72713VxA02, abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, clsA05), new C72683Vu(clsA05, null), this, mapA0w);
        return AnonymousClass001.A0v(mapA0w.values());
    }

    @Override // p000X.C4Ud
    public ArrayList A04(AbstractC38111ku abstractC38111ku, AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        Class cls = abstractC38111ku._class;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        A02(abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, cls), new C72683Vu(cls, null), linkedHashMapA10, linkedHashSet);
        List<C72683Vu> listA0s = abstractC72713VxA02.A0s(abstractC65042x3);
        if (listA0s != null) {
            for (C72683Vu c72683Vu : listA0s) {
                A02(abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu._class), c72683Vu, linkedHashMapA10, linkedHashSet);
            }
        }
        LinkedHashSet linkedHashSet2 = this._registeredSubtypes;
        if (linkedHashSet2 != null) {
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                C72683Vu c72683Vu2 = (C72683Vu) it.next();
                if (cls.isAssignableFrom(c72683Vu2._class)) {
                    A02(abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu2._class), c72683Vu2, linkedHashMapA10, linkedHashSet);
                }
            }
        }
        return A00(cls, linkedHashMapA10, linkedHashSet);
    }

    @Override // p000X.C4Ud
    public ArrayList A05(AbstractC63372to abstractC63372to, C38381lL c38381lL) {
        Class cls = c38381lL.A05;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        A02(abstractC63372to, c38381lL, new C72683Vu(cls, null), linkedHashMapA10, linkedHashSet);
        LinkedHashSet linkedHashSet2 = this._registeredSubtypes;
        if (linkedHashSet2 != null) {
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                C72683Vu c72683Vu = (C72683Vu) it.next();
                if (cls.isAssignableFrom(c72683Vu._class)) {
                    A02(abstractC63372to, C83133tJ.A01(abstractC63372to, abstractC63372to, c72683Vu._class), c72683Vu, linkedHashMapA10, linkedHashSet);
                }
            }
        }
        return A00(cls, linkedHashMapA10, linkedHashSet);
    }
}
