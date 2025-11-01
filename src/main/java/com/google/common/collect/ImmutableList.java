package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p000X.AbstractC53412Zr;
import p000X.AbstractC63002tA;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C1AB;
import p000X.C1AF;
import p000X.C1C4;
import p000X.C4GG;
import p000X.C7MU;
import p000X.L76;

/* loaded from: classes2.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {
    public static final C7MU EMPTY_ITR = new C1AB(RegularImmutableList.A02, 0);
    public static final long serialVersionUID = -889275714;

    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public final Object[] elements;

        public SerializedForm(Object[] elements) {
            this.elements = elements;
        }

        public Object readResolve() {
            return ImmutableList.copyOf(this.elements);
        }
    }

    public static ImmutableList asImmutableList(Object[] elements) {
        return asImmutableList(elements, elements.length);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builderWithExpectedSize(int expectedSize) {
        if (expectedSize >= 0) {
            return new Builder(expectedSize);
        }
        L76.A00(expectedSize, "expectedSize");
        throw C0RU.createAndThrow();
    }

    public static ImmutableList construct(Object... elements) {
        C1AF.A00(elements, elements.length);
        return asImmutableList(elements);
    }

    public static ImmutableList copyOf(Iterator elements) {
        if (!elements.hasNext()) {
            return m410of();
        }
        Object next = elements.next();
        if (!elements.hasNext()) {
            return m411of(next);
        }
        Builder builder = new Builder();
        builder.add(next);
        builder.addAll(elements);
        return builder.build();
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static ImmutableList sortedCopyOf(Comparator comparator, Iterable elements) {
        if (comparator == null) {
            Preconditions.checkNotNull(comparator);
            throw C0RU.createAndThrow();
        }
        Object[] objArrA0D = AbstractC53412Zr.A0D(elements);
        C1AF.A00(objArrA0D, objArrA0D.length);
        Arrays.sort(objArrA0D, comparator);
        return asImmutableList(objArrA0D);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int index, Object element) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int index, Collection newElements) {
        throw AnonymousClass001.A0p();
    }

    @Override // com.google.common.collect.ImmutableCollection
    @Deprecated
    public final ImmutableList asList() {
        return this;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return indexOf(object) >= 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] dst, int offset) {
        int size = size();
        for (int i = 0; i < size; i++) {
            dst[offset + i] = get(i);
        }
        return offset + size;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            int size = size();
            if (size != list.size()) {
                return false;
            }
            if (!(this instanceof RandomAccess) || !(list instanceof RandomAccess)) {
                Iterator<E> it = iterator();
                Iterator<E> it2 = list.iterator();
                while (it.hasNext()) {
                    if (!it2.hasNext() || !Objects.equal(it.next(), it2.next())) {
                        return false;
                    }
                }
                return !it2.hasNext();
            }
            for (int i = 0; i < size; i++) {
                if (!Objects.equal(get(i), list.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i = 0; i < size; i++) {
            iHashCode = (((iHashCode * 31) + get(i).hashCode()) ^ (-1)) ^ (-1);
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object object) {
        if (object != null) {
            if (this instanceof RandomAccess) {
                int size = size();
                for (int i = 0; i < size; i++) {
                    if (object.equals(get(i))) {
                        return i;
                    }
                }
            } else {
                ListIterator listIterator = listIterator();
                while (listIterator.hasNext()) {
                    if (Objects.equal(object, listIterator.next())) {
                        return listIterator.previousIndex();
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object object) {
        if (object == null) {
            return -1;
        }
        if (!(this instanceof RandomAccess)) {
            ListIterator listIterator = listIterator(size());
            while (listIterator.hasPrevious()) {
                if (Objects.equal(object, listIterator.previous())) {
                    return listIterator.nextIndex();
                }
            }
            return -1;
        }
        int size = size();
        do {
            size--;
            if (size < 0) {
                return -1;
            }
        } while (!object.equals(get(size)));
        return size;
    }

    @Override // java.util.List
    public C7MU listIterator(int index) {
        int size = size();
        if (index < 0 || index > size) {
            Preconditions.checkPositionIndex(index, size);
        }
        return isEmpty() ? EMPTY_ITR : new C1AB(this, index);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int index) {
        throw AnonymousClass001.A0p();
    }

    public ImmutableList reverse() {
        return size() <= 1 ? this : new ReverseImmutableList(this);
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int index, Object element) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.util.List
    public ImmutableList subList(int fromIndex, int toIndex) {
        int size = size();
        if (fromIndex < 0 || toIndex < fromIndex || toIndex > size) {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size);
        }
        int i = toIndex - fromIndex;
        return i == size() ? this : i == 0 ? m410of() : subListUnchecked(fromIndex, toIndex);
    }

    public ImmutableList subListUnchecked(int fromIndex, int toIndex) {
        return new SubList(fromIndex, toIndex - fromIndex);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(toArray());
    }

    /* renamed from: of */
    public static ImmutableList m413of(Object e1, Object e2, Object e3) {
        return construct(e1, e2, e3);
    }

    /* renamed from: of */
    public static ImmutableList m411of(Object e1) {
        return construct(e1);
    }

    /* renamed from: of */
    public static ImmutableList m410of() {
        return RegularImmutableList.A02;
    }

    /* renamed from: of */
    public static ImmutableList m414of(Object e1, Object e2, Object e3, Object e4) {
        return construct(e1, e2, e3, e4);
    }

    /* renamed from: of */
    public static ImmutableList m412of(Object e1, Object e2) {
        return construct(e1, e2);
    }

    /* renamed from: of */
    public static ImmutableList m417of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7) {
        return construct(e1, e2, e3, e4, e5, e6, e7);
    }

    /* renamed from: of */
    public static ImmutableList m415of(Object e1, Object e2, Object e3, Object e4, Object e5) {
        return construct(e1, e2, e3, e4, e5);
    }

    /* renamed from: of */
    public static ImmutableList m418of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8);
    }

    /* renamed from: of */
    public static ImmutableList m416of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6) {
        return construct(e1, e2, e3, e4, e5, e6);
    }

    /* renamed from: of */
    public static ImmutableList m419of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, Object e9) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9);
    }

    /* renamed from: of */
    public static ImmutableList m422of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, Object e9, Object e10, Object e11, Object e12, Object... others) {
        int length = others.length;
        Object[] objArr = new Object[length + 12];
        objArr[0] = e1;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        objArr[6] = e7;
        objArr[7] = e8;
        objArr[8] = e9;
        objArr[9] = e10;
        objArr[10] = e11;
        objArr[11] = e12;
        System.arraycopy(others, 0, objArr, 12, length);
        return construct(objArr);
    }

    /* renamed from: of */
    public static ImmutableList m420of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, Object e9, Object e10) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10);
    }

    /* renamed from: of */
    public static ImmutableList m421of(Object e1, Object e2, Object e3, Object e4, Object e5, Object e6, Object e7, Object e8, Object e9, Object e10, Object e11) {
        return construct(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10, e11);
    }

    public final class Builder extends AbstractC63002tA {
        public Builder(int capacity) {
            if (capacity < 0) {
                L76.A00(capacity, "initialCapacity");
                throw C0RU.createAndThrow();
            }
            this.A02 = new Object[capacity];
            this.A00 = 0;
        }

        @Override // p000X.AbstractC63002tA, p000X.C1C4
        public /* bridge */ /* synthetic */ C1C4 add(Object element) {
            add(element);
            return this;
        }

        public Builder addAll(Iterator elements) {
            while (elements.hasNext()) {
                add(elements.next());
            }
            return this;
        }

        @Override // p000X.C1C4
        public ImmutableList build() {
            this.A01 = true;
            return ImmutableList.asImmutableList(this.A02, this.A00);
        }

        @NeverInline
        public ImmutableList buildSorted(Comparator comparator) {
            this.A01 = true;
            Arrays.sort(this.A02, 0, this.A00, comparator);
            return ImmutableList.asImmutableList(this.A02, this.A00);
        }

        public Builder() {
            this(4);
        }

        @Override // p000X.AbstractC63002tA, p000X.C1C4
        public /* bridge */ /* synthetic */ C1C4 add(Object[] elements) {
            add(elements);
            return this;
        }

        public Builder addAll(Iterable elements) {
            super.A05(elements);
            return this;
        }

        @Override // p000X.AbstractC63002tA, p000X.C1C4
        public /* bridge */ /* synthetic */ AbstractC63002tA add(Object element) {
            add(element);
            return this;
        }

        @Override // p000X.AbstractC63002tA, p000X.C1C4
        public Builder add(Object element) {
            super.add(element);
            return this;
        }

        @Override // p000X.AbstractC63002tA, p000X.C1C4
        public Builder add(Object... elements) {
            super.add(elements);
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public class ReverseImmutableList<E> extends ImmutableList<E> {
        public final transient ImmutableList A00;

        public ReverseImmutableList(ImmutableList backingList) {
            this.A00 = backingList;
        }

        private int A00(int index) {
            return (size() - 1) - index;
        }

        private int A01(int index) {
            return size() - index;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return this.A00.A0I();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return this.A00.contains(object);
        }

        @Override // java.util.List
        public Object get(int index) {
            int size = size();
            if (index < 0 || index >= size) {
                Preconditions.checkElementIndex(index, size);
            }
            return this.A00.get(A00(index));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object object) {
            int iLastIndexOf = this.A00.lastIndexOf(object);
            if (iLastIndexOf >= 0) {
                return A00(iLastIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object object) {
            int iIndexOf = this.A00.indexOf(object);
            if (iIndexOf >= 0) {
                return A00(iIndexOf);
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // com.google.common.collect.ImmutableList
        public ImmutableList reverse() {
            return this.A00;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.A00.size();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList subList(int fromIndex, int toIndex) {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, size());
            return this.A00.subList(A01(toIndex), A01(fromIndex)).reverse();
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }
    }

    public class SubList extends ImmutableList<E> {
        public final transient int A00;
        public final transient int A01;

        public SubList(int offset, int length) {
            this.A01 = offset;
            this.A00 = length;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int A0G() {
            return ImmutableList.this.A0H() + this.A01 + this.A00;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int A0H() {
            return ImmutableList.this.A0H() + this.A01;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public Object[] A0J() {
            return ImmutableList.this.A0J();
        }

        @Override // java.util.List
        public Object get(int index) {
            int i = this.A00;
            if (index < 0 || index >= i) {
                Preconditions.checkElementIndex(index, i);
            }
            return ImmutableList.this.get(index + this.A01);
        }

        @Override // com.google.common.collect.ImmutableList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int index) {
            return super.listIterator(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.A00;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList subList(int fromIndex, int toIndex) {
            Preconditions.checkPositionIndexes(fromIndex, toIndex, this.A00);
            ImmutableList immutableList = ImmutableList.this;
            int i = this.A01;
            return immutableList.subList(fromIndex + i, toIndex + i);
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return super.listIterator();
        }
    }

    public static ImmutableList asImmutableList(Object[] elements, int length) {
        if (length == 0) {
            return m410of();
        }
        return new RegularImmutableList(elements, length);
    }

    public static ImmutableList copyOf(Collection elements) {
        if (elements instanceof ImmutableCollection) {
            ImmutableList immutableListAsList = ((ImmutableCollection) elements).asList();
            if (immutableListAsList.A0I()) {
                return asImmutableList(immutableListAsList.toArray());
            }
            return immutableListAsList;
        }
        return construct(elements.toArray());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.List
    public C7MU listIterator() {
        return listIterator(0);
    }

    public static ImmutableList copyOf(Iterable elements) {
        if (elements != null) {
            if (elements instanceof Collection) {
                return copyOf((Collection) elements);
            }
            return copyOf(elements.iterator());
        }
        Preconditions.checkNotNull(elements);
        throw C0RU.createAndThrow();
    }

    public static ImmutableList copyOf(Object[] elements) {
        if (elements.length == 0) {
            return m410of();
        }
        return construct((Object[]) elements.clone());
    }
}
