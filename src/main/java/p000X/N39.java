package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class N39 {
    public final String A00;
    public final Map A01;
    public final Set A02;
    public final Set A03;

    public N39(String str, Map map, Set set, Set set2) {
        this.A00 = str;
        this.A01 = map;
        this.A02 = set;
        this.A03 = set2;
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N39)) {
            return false;
        }
        N39 n39 = (N39) obj;
        if (!C24750yX.areEqual(this.A00, n39.A00) || !C24750yX.areEqual(this.A01, n39.A01) || !C24750yX.areEqual(this.A02, n39.A02)) {
            return false;
        }
        Set set2 = this.A03;
        if (set2 == null || (set = n39.A03) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        Collection collectionA00;
        String str = this.A00;
        String strA00 = AbstractC47003MZz.A00(C50194OGc.A00(this.A01.values(), 2));
        String strA002 = AbstractC47003MZz.A00(this.A02);
        Set set = this.A03;
        if (set == null || (collectionA00 = C50194OGc.A00(set, 3)) == null) {
            collectionA00 = C17700kr.A00;
        }
        return AbstractC18280lx.A0n(AbstractC10760Rg.A18("\n            |TableInfo {\n            |    name = '", str, "',\n            |    columns = {", strA00, "\n            |    foreignKeys = {", strA002, "\n            |    indices = {", AbstractC47003MZz.A00(collectionA00), "\n            |}\n        "));
    }
}
