package p000X;

import java.util.Map;

/* renamed from: X.TxT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public class C59776TxT implements Map.Entry, C0SI {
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
        return this instanceof S51 ? ((S51) this).A01 : this.A01;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int iA03 = AnonymousClass001.A03(getKey());
        Object value = getValue();
        return iA03 ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (!(this instanceof S51)) {
            throw AnonymousClass002.A0B();
        }
        S51 s51 = (S51) this;
        Object value = s51.getValue();
        s51.A01 = obj;
        C59764Twz c59764Twz = s51.A00;
        Object key = s51.getKey();
        S56 s56 = c59764Twz.A00;
        U00 u00 = s56.A03;
        if (u00.containsKey(key)) {
            if (s56.hasNext()) {
                Object objA03 = s56.A03();
                u00.put(key, obj);
                S56.A00(s56, u00.A03, objA03, AnonymousClass001.A03(objA03), 0);
            } else {
                u00.put(key, obj);
            }
            s56.A00 = u00.A00;
        }
        return value;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(getKey());
        sbA0k.append('=');
        return AnonymousClass001.A0b(getValue(), sbA0k);
    }
}
