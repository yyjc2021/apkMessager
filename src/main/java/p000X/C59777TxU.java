package p000X;

import java.util.Map;

/* renamed from: X.TxU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C59777TxU implements Map.Entry, C0SI {
    public Object A00;
    public Object A01;

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && C24750yX.areEqual(entry.getKey(), getKey()) && C24750yX.areEqual(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.A00;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this instanceof U5M ? ((U5M) this).A01.A02 : this instanceof U5L ? ((U5L) this).A00 : this.A01;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int iA03 = AnonymousClass001.A03(getKey());
        Object value = getValue();
        return iA03 ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (this instanceof U5M) {
            U5M u5m = (U5M) this;
            C58389TCp c58389TCp = u5m.A01;
            Object obj2 = c58389TCp.A02;
            C58389TCp c58389TCp2 = new C58389TCp(obj, c58389TCp.A01, c58389TCp.A00);
            u5m.A01 = c58389TCp2;
            u5m.A00.put(u5m.getKey(), c58389TCp2);
            return obj2;
        }
        if (!(this instanceof U5L)) {
            throw AnonymousClass002.A0B();
        }
        U5L u5l = (U5L) this;
        Object value = u5l.getValue();
        u5l.A00 = obj;
        Tx0 tx0 = u5l.A01;
        Object key = u5l.getKey();
        U5S u5s = tx0.A00;
        U02 u02 = u5s.A03;
        if (!u02.containsKey(key)) {
            return value;
        }
        if (u5s.hasNext()) {
            Object objA02 = u5s.A02();
            u02.put(key, obj);
            U5S.A00(objA02, u5s, u02.A04, AnonymousClass001.A03(objA02), 0);
        } else {
            u02.put(key, obj);
        }
        u5s.A00 = u02.A00;
        return value;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(getKey());
        sbA0k.append('=');
        return AnonymousClass001.A0b(getValue(), sbA0k);
    }
}
