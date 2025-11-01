package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapWithDefault;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10570Qk<K, V> implements MapWithDefault<K, V>, C0SI {
    public Map A00;
    public Function1 A01;

    public boolean containsKey(Object obj) {
        return this.A00.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return this.A00.containsValue(obj);
    }

    public final /* bridge */ Set entrySet() {
        return this.A00.entrySet();
    }

    public boolean equals(Object obj) {
        return this.A00.equals(obj);
    }

    public Object get(Object obj) {
        return this.A00.get(obj);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    public final /* bridge */ Set keySet() {
        return this.A00.keySet();
    }

    public final /* bridge */ int size() {
        return this.A00.size();
    }

    public String toString() {
        return this.A00.toString();
    }

    public final /* bridge */ Collection values() {
        return this.A00.values();
    }

    public void clear() {
        throw AnonymousClass002.A0B();
    }

    public Object put(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    public void putAll(Map map) {
        throw AnonymousClass002.A0B();
    }

    public Object remove(Object obj) {
        throw AnonymousClass002.A0B();
    }
}
