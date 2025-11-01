package p000X;

import java.util.Map;

/* renamed from: X.RXg */
/* loaded from: classes10.dex */
public final class C55019RXg implements Map.Entry, C0SI {
    public Object A00;
    public Object A01;

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C55019RXg) {
                C55019RXg c55019RXg = (C55019RXg) obj;
                if (!C24750yX.areEqual(this.A00, c55019RXg.A00) || !C24750yX.areEqual(this.A01, c55019RXg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.A00;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.A01;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A02(this.A01);
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw AnonymousClass002.A0B();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MapEntry(key=");
        sbA0k.append(this.A00);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
