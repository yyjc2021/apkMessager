package p000X;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Rcn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55223Rcn extends AbstractMap {
    public transient Collection A00;
    public transient Set A01;
    public final transient Map A02;
    public final /* synthetic */ AbstractC51893PMa A03;

    public C55223Rcn(AbstractC51893PMa abstractC51893PMa, Map map) {
        this.A03 = abstractC51893PMa;
        this.A02 = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Map map = this.A02;
        AbstractC51893PMa abstractC51893PMa = this.A03;
        Map map2 = abstractC51893PMa.A01;
        if (map != map2) {
            RXE rxe = new RXE(this);
            while (rxe.hasNext()) {
                rxe.next();
                rxe.remove();
            }
            return;
        }
        Iterator itA0u = C18O.A0u(map2);
        while (itA0u.hasNext()) {
            ((Collection) itA0u.next()).clear();
        }
        map2.clear();
        abstractC51893PMa.A00 = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.A02;
        if (map == null) {
            throw null;
        }
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.A01;
        if (set != null) {
            return set;
        }
        C51898PMf c51898PMf = new C51898PMf(this);
        this.A01 = c51898PMf;
        return c51898PMf;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.A02.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        Map map = this.A02;
        Object obj2 = null;
        if (map == null) {
            throw null;
        }
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        return this.A03.A00(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.A02.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        AbstractC51893PMa abstractC51893PMa = this.A03;
        Set set = ((AbstractC54599RDg) abstractC51893PMa).A01;
        if (set != null) {
            return set;
        }
        C51897PMe c51897PMe = new C51897PMe(abstractC51893PMa, abstractC51893PMa.A01);
        ((AbstractC54599RDg) abstractC51893PMa).A01 = c51897PMe;
        return c51897PMe;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.A02.remove(obj);
        if (collection == null) {
            return null;
        }
        AbstractC51893PMa abstractC51893PMa = this.A03;
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        arrayListA0u.addAll(collection);
        abstractC51893PMa.A00 -= collection.size();
        collection.clear();
        return arrayListA0u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.A02.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.A02.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.A00;
        if (collection != null) {
            return collection;
        }
        C55211Rcb c55211Rcb = new C55211Rcb(this);
        this.A00 = c55211Rcb;
        return c55211Rcb;
    }

    public C55223Rcn() {
    }
}
