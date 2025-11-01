package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Hep, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36880Hep extends AbstractC36875Hek {
    public final LEF A00;
    public final C36878Hen A01;
    public final String A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;
    public final Set A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36880Hep(LEF lef, C36878Hen c36878Hen, String str, Map map, Set set) {
        super(lef, c36878Hen, str);
        C24750yX.A0G(set, 3);
        this.A02 = str;
        this.A05 = map;
        this.A06 = set;
        this.A01 = c36878Hen;
        this.A00 = lef;
        this.A04 = map;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entry = (Map.Entry) itA12.next();
            if (this.A06.contains(entry.getKey())) {
                linkedHashMapA10.put(entry.getKey(), entry.getValue());
            }
        }
        this.A03 = linkedHashMapA10;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36880Hep) {
                C36880Hep c36880Hep = (C36880Hep) obj;
                if (!C24750yX.areEqual(this.A02, c36880Hep.A02) || !C24750yX.areEqual(this.A05, c36880Hep.A05) || !C24750yX.areEqual(this.A06, c36880Hep.A06) || !C24750yX.areEqual(this.A01, c36880Hep.A01) || this.A00 != c36880Hep.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A05, AbstractC93734aB.A03(this.A02)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Batched(_appId=");
        sbA0k.append(this.A02);
        sbA0k.append(", params=");
        sbA0k.append(this.A05);
        sbA0k.append(", _rootParams=");
        sbA0k.append(this.A06);
        sbA0k.append(", _cacheTtl=");
        sbA0k.append(this.A01);
        sbA0k.append(", _queryPurpose=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
