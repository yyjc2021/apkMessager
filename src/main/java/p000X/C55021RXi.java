package p000X;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import redex.C$StoreFenceHelper;

/* renamed from: X.RXi */
/* loaded from: classes10.dex */
public final class C55021RXi<K, V> implements Map<K, V>, C0SI {
    public C55022RXj A00;
    public C55023RXk A01;
    public AbstractC56237Ryl A02;
    public C55006RWp A03;

    @Override // java.util.Map
    public void clear() {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object compute(Object obj, BiFunction biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object computeIfAbsent(Object obj, Function function) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.A02.A06(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.A02.A07(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        C55022RXj c55022RXj = this.A00;
        if (c55022RXj != null) {
            return c55022RXj;
        }
        AbstractC56237Ryl abstractC56237Ryl = this.A02;
        C24750yX.A0G(abstractC56237Ryl, 1);
        C55022RXj c55022RXj2 = new C55022RXj();
        c55022RXj2.A00 = abstractC56237Ryl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c55022RXj2;
        return c55022RXj2;
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C24750yX.areEqual(this.A02, ((C55021RXi) obj).A02);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.A02.A04(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.A02.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.A02.A01 == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        C55023RXk c55023RXk = this.A01;
        if (c55023RXk != null) {
            return c55023RXk;
        }
        AbstractC56237Ryl abstractC56237Ryl = this.A02;
        C24750yX.A0G(abstractC56237Ryl, 1);
        C55023RXk c55023RXk2 = new C55023RXk();
        c55023RXk2.A00 = abstractC56237Ryl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c55023RXk2;
        return c55023RXk2;
    }

    @Override // java.util.Map
    public Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public Object replace(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction biFunction) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return this.A02.A01;
    }

    public String toString() {
        return this.A02.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        C55006RWp c55006RWp = this.A03;
        if (c55006RWp != null) {
            return c55006RWp;
        }
        AbstractC56237Ryl abstractC56237Ryl = this.A02;
        C24750yX.A0G(abstractC56237Ryl, 1);
        C55006RWp c55006RWp2 = new C55006RWp();
        c55006RWp2.A00 = abstractC56237Ryl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c55006RWp2;
        return c55006RWp2;
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw AnonymousClass002.A0B();
    }

    @Override // java.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        throw AnonymousClass002.A0B();
    }
}
