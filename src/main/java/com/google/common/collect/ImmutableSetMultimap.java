package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC53328QCk;
import p000X.AbstractC53954Qjm;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C131256Fq;
import p000X.C1F6;
import p000X.C4B1;
import p000X.C4GG;
import p000X.C678337e;
import p000X.QCD;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class ImmutableSetMultimap extends ImmutableMultimap implements C4B1 {
    public static final long serialVersionUID = 0;
    public transient ImmutableSet A00;
    public transient ImmutableSet A01;

    private void readObject(ObjectInputStream stream) throws Throwable {
        stream.defaultReadObject();
        Comparator comparator = (Comparator) stream.readObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(AbstractC10760Rg.A0V(AbstractC93724aA.A00(742), i));
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = stream.readObject();
            object.getClass();
            int i4 = stream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException(AbstractC10760Rg.A0V(AbstractC93724aA.A00(746), i4));
            }
            C1F6 c1f6 = comparator == null ? new C1F6() : new C678337e(comparator);
            int i5 = 0;
            do {
                Object object2 = stream.readObject();
                object2.getClass();
                c1f6.A08(object2);
                i5++;
            } while (i5 < i4);
            ImmutableSet immutableSetBuild = c1f6.build();
            if (immutableSetBuild.size() != i4) {
                throw new InvalidObjectException(AnonymousClass001.A0Z(object, "Duplicate key-value pairs exist for key ", AnonymousClass001.A0k()));
            }
            builder.put(object, immutableSetBuild);
            i2 += i4;
        }
        try {
            AbstractC53328QCk.A00.A00(this, builder.buildOrThrow());
            try {
                AbstractC53328QCk.A01.A00.set(this, Integer.valueOf(i2));
                QCD.A00.A00(this, comparator == null ? RegularImmutableSet.A05 : ImmutableSortedSet.A0C(comparator));
            } catch (IllegalAccessException e) {
                throw AnonymousClass001.A0J(e);
            }
        } catch (IllegalArgumentException e2) {
            throw new InvalidObjectException(e2.getMessage()).initCause(e2);
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        ImmutableSet immutableSet = this.A00;
        stream.writeObject(immutableSet instanceof ImmutableSortedSet ? ((ImmutableSortedSet) immutableSet).comparator() : null);
        AbstractC53954Qjm.A02(this, stream);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: A0G */
    public /* bridge */ /* synthetic */ ImmutableCollection AS3() {
        ImmutableSet immutableSet = this.A01;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet();
        entrySet.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* renamed from: A0I */
    public /* bridge */ /* synthetic */ ImmutableCollection AWR(Object key) {
        return (ImmutableCollection) MoreObjects.firstNonNull(((ImmutableMultimap) this).A01.get(key), this.A00);
    }

    @Override // com.google.common.collect.ImmutableMultimap, p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AS3() {
        ImmutableSet immutableSet = this.A01;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet();
        entrySet.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = entrySet;
        return entrySet;
    }

    @Override // p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AWR(Object key) {
        return (ImmutableCollection) MoreObjects.firstNonNull(((ImmutableMultimap) this).A01.get(key), this.A00);
    }

    @Override // p000X.C4B1
    /* renamed from: AWU */
    public /* bridge */ /* synthetic */ Set AWR(Object key) {
        return (ImmutableSet) MoreObjects.firstNonNull(((ImmutableMultimap) this).A01.get(key), this.A00);
    }

    @Override // p000X.C4G6
    @Deprecated
    public /* bridge */ /* synthetic */ Collection CoB(Object key) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4B1
    /* renamed from: CoD */
    public /* bridge */ /* synthetic */ Set CoB(Object obj) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4G6
    @Deprecated
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        throw AnonymousClass001.A0p();
    }

    public final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public transient ImmutableSetMultimap A00;

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) object;
            return this.A00.AI5(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public C4GG iterator() {
            return new C131256Fq(this.A00);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ((ImmutableMultimap) this.A00).A00;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return new C131256Fq(this.A00);
        }
    }
}
