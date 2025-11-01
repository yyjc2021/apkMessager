package p000X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.4pJ */
/* loaded from: classes4.dex */
public final class C101854pJ {
    public static final C101854pJ A01 = new C101864pK().A00();
    public final Map A00;

    public C101854pJ(C101854pJ c101854pJ) {
        this.A00 = new HashMap(c101854pJ.A00);
    }

    public final int A00(String str, int i) {
        Object objValueOf = Integer.valueOf(i);
        Object obj = this.A00.get(str);
        if (obj instanceof Integer) {
            objValueOf = obj;
        }
        return AnonymousClass001.A01(objValueOf);
    }

    public final String A01(String str) {
        Object obj = this.A00.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public boolean equals(Object obj) {
        Object[] objArr;
        Object[] objArr2;
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                Map map = this.A00;
                Set setKeySet = map.keySet();
                Map map2 = ((C101854pJ) obj).A00;
                if (C24750yX.areEqual(setKeySet, map2.keySet())) {
                    for (Object obj2 : setKeySet) {
                        Object obj3 = map.get(obj2);
                        Object obj4 = map2.get(obj2);
                        if (obj3 != null) {
                            if (obj4 != null) {
                                if (!((!(obj3 instanceof Object[]) || (objArr = (Object[]) obj3) == null || !(obj4 instanceof Object[]) || (objArr2 = (Object[]) obj4) == null) ? obj3.equals(obj4) : C10M.A0M(objArr, objArr2))) {
                                }
                            }
                        } else if (obj3 == obj4) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Iterator it = this.A00.entrySet().iterator();
        int iA00 = 0;
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            Object value = entryA13.getValue();
            iA00 += value instanceof Object[] ? AnonymousClass001.A00(entryA13.getKey()) ^ Arrays.deepHashCode((Object[]) value) : entryA13.hashCode();
        }
        return iA00 * 31;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("Data {", C18O.A0j(", ", this.A00.entrySet(), C160527fe.A00), "}");
    }

    public C101854pJ(Map map) {
        this.A00 = new HashMap(map);
    }
}
