package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableEntry;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import p000X.AbstractC50880OgH;
import p000X.C103594st;
import p000X.C103624sw;
import p000X.C18O;
import p000X.C4B1;
import p000X.C4GT;
import p000X.C4NG;
import p000X.C50873OgA;
import p000X.C50894OgW;
import p000X.C59922nn;
import p000X.C5LF;
import p000X.InterfaceC83833ut;

/* loaded from: classes3.dex */
public abstract class AbstractMapBasedMultimap extends AbstractC50880OgH implements Serializable {
    public static final long serialVersionUID = 2447537837011683357L;
    public transient int A00;
    public transient Map A01;

    @Override // p000X.AbstractC50880OgH
    public InterfaceC83833ut A09() {
        return new C103594st(this);
    }

    @Override // p000X.AbstractC50880OgH
    public Collection A0A() {
        return this instanceof C4B1 ? new C103624sw(this) : new C50894OgW(this);
    }

    @Override // p000X.AbstractC50880OgH
    public Collection A0B() {
        return new AbstractCollection<V>() { // from class: X.4cP
            @Override // java.util.AbstractCollection, java.util.Collection
            public void clear() {
                this.clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public boolean contains(Object o) {
                return this.containsValue(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public Iterator iterator() {
                return this.A0D();
            }

            @Override // java.util.AbstractCollection, java.util.Collection
            public int size() {
                return this.size();
            }
        };
    }

    @Override // p000X.AbstractC50880OgH
    public Iterator A0C() {
        return new C4NG() { // from class: X.4cX
            {
                super(this.A00);
            }

            @Override // p000X.C4NG
            public /* bridge */ /* synthetic */ Object A00(Object key, Object value) {
                return new ImmutableEntry(key, value);
            }
        };
    }

    @Override // p000X.AbstractC50880OgH
    public Iterator A0D() {
        return new C4NG() { // from class: X.464
            {
                super(this.A00);
            }
        };
    }

    @Override // p000X.AbstractC50880OgH
    public Map A0E() {
        return new C5LF(this, this.A01);
    }

    @Override // p000X.AbstractC50880OgH
    public Set A0F() {
        return new C4GT(this, this.A01);
    }

    public Collection A0G() {
        return Collections.emptyList();
    }

    public abstract Collection A0H();

    public Collection A0I(Object key) {
        return A0H();
    }

    public Collection A0J(Object key, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new C59922nn(null, this, key, list) : new C50873OgA(null, this, key, list);
    }

    public Collection A0K(Collection collection) {
        return Collections.unmodifiableList((List) collection);
    }

    public final void A0L(Map map) {
        this.A01 = map;
        this.A00 = 0;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            Collection collection = (Collection) itA0u.next();
            Preconditions.checkArgument(!collection.isEmpty());
            this.A00 += collection.size();
        }
    }

    @Override // p000X.C4G6
    public Collection AWR(Object key) {
        Collection collectionA0I = (Collection) this.A01.get(key);
        if (collectionA0I == null) {
            collectionA0I = A0I(key);
        }
        return A0J(key, collectionA0I);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public void Cjv(Object key, Object value) {
        Collection collection = (Collection) this.A01.get(key);
        if (collection != null) {
            if (collection.add(value)) {
                this.A00++;
            }
        } else {
            Collection collectionA0I = A0I(key);
            if (!collectionA0I.add(value)) {
                throw new AssertionError("New Collection violated the Collection spec");
            }
            this.A00++;
            this.A01.put(key, collectionA0I);
        }
    }

    @Override // p000X.C4G6
    public Collection CoB(Object key) {
        Collection collection = (Collection) this.A01.remove(key);
        if (collection == null) {
            return A0G();
        }
        Collection collectionA0H = A0H();
        collectionA0H.addAll(collection);
        this.A00 -= collection.size();
        collection.clear();
        return A0K(collectionA0H);
    }

    @Override // p000X.C4G6
    public Collection CqK(Iterable key, Object values) {
        Iterator it = key.iterator();
        if (!it.hasNext()) {
            return CoB(values);
        }
        Collection collectionA0I = (Collection) this.A01.get(values);
        if (collectionA0I == null) {
            collectionA0I = A0I(values);
            this.A01.put(values, collectionA0I);
        }
        Collection collectionA0H = A0H();
        collectionA0H.addAll(collectionA0I);
        this.A00 -= collectionA0I.size();
        collectionA0I.clear();
        while (it.hasNext()) {
            if (collectionA0I.add(it.next())) {
                this.A00++;
            }
        }
        return A0K(collectionA0H);
    }

    @Override // p000X.C4G6
    public void clear() {
        Iterator it = this.A01.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.A01.clear();
        this.A00 = 0;
    }

    @Override // p000X.C4G6
    public boolean containsKey(Object key) {
        return this.A01.containsKey(key);
    }

    @Override // p000X.C4G6
    public int size() {
        return this.A00;
    }
}
