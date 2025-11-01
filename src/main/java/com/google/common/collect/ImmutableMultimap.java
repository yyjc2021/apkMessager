package com.google.common.collect;

import dalvik.annotation.optimization.NeverInline;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC50862Ofx;
import p000X.C131256Fq;
import p000X.C177348Uj;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C9XS;
import p000X.ECE;
import p000X.InterfaceC83833ut;
import p000X.QRh;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class ImmutableMultimap extends C9XS implements Serializable {
    public static final long serialVersionUID = 0;
    public final transient int A00;
    public final transient ImmutableMap A01;

    /* loaded from: classes4.dex */
    public class Keys<K> extends ImmutableMultiset<K> {
        public Keys() {
        }

        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use KeysSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableMultiset
        public ImmutableSet A0K() {
            return ImmutableMultimap.this.A01.keySet();
        }

        @Override // com.google.common.collect.ImmutableMultiset
        public QRh A0M(int index) {
            Map.Entry entry = (Map.Entry) ImmutableMultimap.this.A01.entrySet().asList().get(index);
            return new Multisets$ImmutableEntry(entry.getKey(), ((Collection) entry.getValue()).size());
        }

        @Override // p000X.InterfaceC83833ut
        public int AIk(Object element) {
            Collection collection = (Collection) ImmutableMultimap.this.A01.get(element);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // p000X.InterfaceC83833ut
        public /* bridge */ /* synthetic */ Set AQI() {
            return A0K();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return ImmutableMultimap.this.A01.containsKey(object);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
        public int size() {
            return ImmutableMultimap.this.A00;
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            ImmutableMultimap immutableMultimap = ImmutableMultimap.this;
            KeysSerializedForm keysSerializedForm = new KeysSerializedForm();
            keysSerializedForm.multimap = immutableMultimap;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return keysSerializedForm;
        }
    }

    /* loaded from: classes4.dex */
    public final class KeysSerializedForm implements Serializable {
        public ImmutableMultimap multimap;

        public Object readResolve() {
            return this.multimap.A0J();
        }
    }

    public ImmutableMultimap(ImmutableMap map, int size) {
        this.A01 = map;
        this.A00 = size;
    }

    @NeverInline
    public static ImmutableMultimap A08(C4G6 multimap) {
        if (multimap instanceof ImmutableMultimap) {
            ImmutableMultimap immutableMultimap = (ImmutableMultimap) multimap;
            if (!immutableMultimap.A01.isPartialView()) {
                return immutableMultimap;
            }
        }
        return ImmutableListMultimap.A02(multimap);
    }

    @Override // p000X.AbstractC50880OgH
    public /* bridge */ /* synthetic */ InterfaceC83833ut A09() {
        return new Keys();
    }

    @Override // p000X.AbstractC50880OgH
    public /* bridge */ /* synthetic */ Collection A0A() {
        return new EntryCollection(this);
    }

    @Override // p000X.AbstractC50880OgH
    public /* bridge */ /* synthetic */ Collection A0B() {
        return new Values(this);
    }

    @Override // p000X.AbstractC50880OgH
    public /* bridge */ /* synthetic */ Iterator A0C() {
        return new C131256Fq(this);
    }

    @Override // p000X.AbstractC50880OgH
    public /* bridge */ /* synthetic */ Iterator A0D() {
        return new C177348Uj(this);
    }

    @Override // p000X.AbstractC50880OgH
    public Map A0E() {
        throw new AssertionError(AbstractC50862Ofx.A00(10));
    }

    @Override // p000X.AbstractC50880OgH
    public Set A0F() {
        throw new AssertionError(ECE.A00(214));
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    /* renamed from: A0G */
    public ImmutableCollection AS3() {
        return (ImmutableCollection) super.AS3();
    }

    public ImmutableCollection A0H() {
        return (ImmutableCollection) super.values();
    }

    /* renamed from: A0I */
    public abstract ImmutableCollection AWR(Object key);

    public ImmutableMultiset A0J() {
        return (ImmutableMultiset) super.Bd1();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Map AA8() {
        return this.A01;
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ InterfaceC83833ut Bd1() {
        return super.Bd1();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    @Deprecated
    public final void Cjv(Object key, Object value) {
        throw new UnsupportedOperationException();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    @Deprecated
    public final void Cjx(Iterable key, Object values) {
        throw new UnsupportedOperationException();
    }

    @Override // p000X.C4G6
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // p000X.C4G6
    public boolean containsKey(Object key) {
        return this.A01.containsKey(key);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public boolean containsValue(Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Set keySet() {
        return this.A01.keySet();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    @Deprecated
    public final boolean remove(Object key, Object value) {
        throw new UnsupportedOperationException();
    }

    @Override // p000X.C4G6
    public int size() {
        return this.A00;
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    /* loaded from: classes4.dex */
    public class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {
        public static final long serialVersionUID = 0;
        public final ImmutableMultimap multimap;

        public EntryCollection(ImmutableMultimap multimap) {
            this.multimap = multimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return this.multimap.A01.isPartialView();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.multimap.AI5(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return new C131256Fq(this.multimap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.multimap.A00;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public C4GG iterator() {
            return new C131256Fq(this.multimap);
        }
    }

    public final class Values<K, V> extends ImmutableCollection<V> {
        public static final long serialVersionUID = 0;
        public final transient ImmutableMultimap A00;

        public Values(ImmutableMultimap multimap) {
            this.A00 = multimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return this.A00.containsValue(object);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] dst, int offset) {
            C4GG it = this.A00.A01.values().iterator();
            while (it.hasNext()) {
                offset = ((ImmutableCollection) it.next()).copyIntoArray(dst, offset);
            }
            return offset;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public C4GG iterator() {
            return new C177348Uj(this.A00);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.A00.A00;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return new C177348Uj(this.A00);
        }
    }
}
