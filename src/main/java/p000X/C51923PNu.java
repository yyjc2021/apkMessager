package p000X;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.PNu */
/* loaded from: classes10.dex */
public final class C51923PNu extends PO3<String, List<String>> {
    public Map A00;

    @Override // p000X.C4IG
    public /* bridge */ /* synthetic */ Object A01() {
        return this.A00;
    }

    @Override // p000X.PO3, java.util.Map
    public boolean containsKey(Object obj) {
        return obj != null && super.containsKey(obj);
    }

    @Override // p000X.PO3, java.util.Map
    public Set entrySet() {
        return C27C.A07(new RE2(0), super.entrySet());
    }

    @Override // p000X.PO3, java.util.Map
    public boolean equals(Object obj) {
        return obj != null && AnonymousClass272.A05(obj, this);
    }

    @Override // p000X.PO3, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return super.get(obj);
    }

    @Override // p000X.PO3, java.util.Map
    public int hashCode() {
        return C27C.A00(entrySet());
    }

    @Override // p000X.PO3, java.util.Map
    public boolean isEmpty() {
        return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
    }

    @Override // p000X.PO3, java.util.Map
    public Set keySet() {
        return C27C.A07(new RE2(1), super.keySet());
    }

    @Override // p000X.PO3, java.util.Map
    public int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }
}
