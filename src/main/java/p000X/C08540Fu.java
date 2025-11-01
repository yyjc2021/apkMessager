package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Fu */
/* loaded from: classes.dex */
public final class C08540Fu implements Map, Serializable, C0SI {
    public static final C08540Fu A00 = new C08540Fu();
    public static final long serialVersionUID = 8246714829545688274L;

    private final Object readResolve() {
        return A00;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return C18170lm.A00;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && ((Map) obj).isEmpty();
    }

    @Override // java.util.Map
    public int hashCode() {
        return 0;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return C18170lm.A00;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return 0;
    }

    public String toString() {
        return "{}";
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return C17700kr.A00;
    }

    @Override // java.util.Map
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        return false;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return null;
    }
}
