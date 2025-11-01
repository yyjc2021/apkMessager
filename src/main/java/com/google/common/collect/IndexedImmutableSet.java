package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMultiset;
import java.util.Iterator;
import p000X.C1284763i;
import p000X.C4GG;

/* loaded from: classes4.dex */
public abstract class IndexedImmutableSet<E> extends ImmutableSet<E> {

    /* renamed from: com.google.common.collect.IndexedImmutableSet$1 */
    public class C04091 extends ImmutableList<E> {
        public C04091() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return IndexedImmutableSet.this.A0I();
        }

        @Override // java.util.List
        public Object get(int index) {
            IndexedImmutableSet indexedImmutableSet = IndexedImmutableSet.this;
            if (indexedImmutableSet instanceof ImmutableMultiset.EntrySet) {
                return ImmutableMultiset.this.A0M(index);
            }
            C1284763i c1284763i = RegularImmutableMultiset.this.A01;
            Preconditions.checkElementIndex(index, c1284763i.A01);
            return c1284763i.A05[index];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IndexedImmutableSet.this.size();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @Override // com.google.common.collect.ImmutableSet
    public ImmutableList A0K() {
        return new ImmutableList<E>() { // from class: com.google.common.collect.IndexedImmutableSet.1
            public C04091() {
            }

            @Override // com.google.common.collect.ImmutableCollection
            public boolean A0I() {
                return IndexedImmutableSet.this.A0I();
            }

            @Override // java.util.List
            public Object get(int index) {
                IndexedImmutableSet indexedImmutableSet = IndexedImmutableSet.this;
                if (indexedImmutableSet instanceof ImmutableMultiset.EntrySet) {
                    return ImmutableMultiset.this.A0M(index);
                }
                C1284763i c1284763i = RegularImmutableMultiset.this.A01;
                Preconditions.checkElementIndex(index, c1284763i.A01);
                return c1284763i.A05[index];
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return IndexedImmutableSet.this.size();
            }

            @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
            public Object writeReplace() {
                return super.writeReplace();
            }
        };
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        return asList().copyIntoArray(dst, offset);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return asList().iterator();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return asList().iterator();
    }
}
