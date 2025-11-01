package com.google.common.collect;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Multiset;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C27C;
import p000X.C4GG;
import p000X.InterfaceC83833ut;
import p000X.QRh;
import p000X.QTY;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements InterfaceC83833ut<E> {
    public static final long serialVersionUID = 912559;
    public transient ImmutableList A00;
    public transient ImmutableSet A01;

    /* loaded from: classes4.dex */
    public final class EntrySet extends IndexedImmutableSet<Multiset.Entry<E>> {
        public static final long serialVersionUID = 0;

        public EntrySet() {
        }

        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException(C18M.A00(881));
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return ImmutableMultiset.this.A0I();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof QRh)) {
                return false;
            }
            QRh qRh = (QRh) o;
            return qRh.A00() > 0 && ImmutableMultiset.this.AIk(qRh.A01()) == qRh.A00();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.A0K().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            ImmutableMultiset immutableMultiset = ImmutableMultiset.this;
            EntrySetSerializedForm entrySetSerializedForm = new EntrySetSerializedForm();
            entrySetSerializedForm.multiset = immutableMultiset;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return entrySetSerializedForm;
        }
    }

    /* loaded from: classes4.dex */
    public class EntrySetSerializedForm implements Serializable {
        public ImmutableMultiset multiset;

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public ImmutableSet A0K() {
        return this instanceof RegularImmutableSortedMultiset ? ((RegularImmutableSortedMultiset) this).A02 : ((ImmutableSortedMultiset) this).A0Q();
    }

    @Override // p000X.InterfaceC83833ut
    /* renamed from: A0L */
    public ImmutableSet entrySet() {
        ImmutableSet entrySet = this.A01;
        if (entrySet == null) {
            entrySet = isEmpty() ? RegularImmutableSet.A05 : new EntrySet();
            this.A01 = entrySet;
        }
        return entrySet;
    }

    public QRh A0M(int i) {
        if (!(this instanceof RegularImmutableSortedMultiset)) {
            return (QRh) ((DescendingImmutableSortedMultiset) this).A00.entrySet().asList().reverse().get(i);
        }
        RegularImmutableSortedMultiset regularImmutableSortedMultiset = (RegularImmutableSortedMultiset) this;
        E e = regularImmutableSortedMultiset.A02.A00.get(i);
        long[] jArr = regularImmutableSortedMultiset.A03;
        int i2 = regularImmutableSortedMultiset.A01 + i;
        return new Multisets$ImmutableEntry(e, (int) (jArr[i2 + 1] - jArr[i2]));
    }

    @Override // p000X.InterfaceC83833ut
    @Deprecated
    public final int Cnu(Object element, int occurrences) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC83833ut
    @Deprecated
    public final boolean Cxu(int i, Object obj) {
        throw AnonymousClass001.A0p();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList asList() {
        ImmutableList immutableList = this.A00;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList immutableListAsList = super.asList();
        this.A00 = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return AIk(object) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        C4GG it = entrySet().iterator();
        while (it.hasNext()) {
            QRh qRh = (QRh) it.next();
            Arrays.fill(dst, offset, qRh.A00() + offset, qRh.A01());
            offset += qRh.A00();
        }
        return offset;
    }

    @Override // java.util.Collection, p000X.InterfaceC83833ut
    public boolean equals(Object object) {
        return QTY.A01(this, object);
    }

    @Override // java.util.Collection, p000X.InterfaceC83833ut
    public int hashCode() {
        return C27C.A00(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return new C4GG(this) { // from class: X.62u
            public int A00;
            public Object A01;
            public final /* synthetic */ ImmutableMultiset A02;
            public final /* synthetic */ Iterator A03;

            public C1283862u(ImmutableMultiset this, final Iterator val$entryIterator) {
                val$entryIterator = val$entryIterator;
                this.A02 = this;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.A00 > 0 || val$entryIterator.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                int iA00 = this.A00;
                if (iA00 <= 0) {
                    QRh qRh = (QRh) val$entryIterator.next();
                    this.A01 = qRh.A01();
                    iA00 = qRh.A00();
                    this.A00 = iA00;
                }
                this.A00 = iA00 - 1;
                Object obj = this.A01;
                obj.getClass();
                return obj;
            }
        };
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, p000X.InterfaceC83833ut
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
