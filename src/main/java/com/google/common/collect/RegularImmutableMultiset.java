package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Set;
import p000X.C1284663h;
import p000X.C1284763i;
import p000X.C1284863m;
import p000X.C1TD;
import p000X.QRh;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    public static final RegularImmutableMultiset A03 = new RegularImmutableMultiset(new C1284763i());
    public transient ImmutableSet A00;
    public final transient C1284763i A01;
    public final transient int A02;

    public final class ElementSet extends IndexedImmutableSet<E> {
        public ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean A0I() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object object) {
            return RegularImmutableMultiset.this.contains(object);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.A01.A01;
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* loaded from: classes10.dex */
    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public int[] counts;
        public Object[] elements;

        public Object readResolve() {
            C1284663h c1284663h = new C1284663h(this.elements.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i >= objArr.length) {
                    return c1284663h.build();
                }
                c1284663h.A01(objArr[i], this.counts[i]);
                i++;
            }
        }
    }

    public RegularImmutableMultiset(C1284763i contents) {
        this.A01 = contents;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = contents.A01;
            if (i >= i2) {
                this.A02 = C1TD.A01(j);
                return;
            } else {
                Preconditions.checkElementIndex(i, i2);
                j += contents.A03[i];
                i++;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public ImmutableSet A0K() {
        ImmutableSet immutableSet = this.A00;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.A00 = elementSet;
        return elementSet;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public QRh A0M(int index) {
        C1284763i c1284763i = this.A01;
        Preconditions.checkElementIndex(index, c1284763i.A01);
        return new C1284863m(c1284763i, index);
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        C1284763i c1284763i = this.A01;
        int iA06 = c1284763i.A06(element);
        if (iA06 == -1) {
            return 0;
        }
        return c1284763i.A03[iA06];
    }

    @Override // p000X.InterfaceC83833ut
    public /* bridge */ /* synthetic */ Set AQI() {
        return A0K();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        return this.A02;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        SerializedForm serializedForm = new SerializedForm();
        int size = entrySet().size();
        serializedForm.elements = new Object[size];
        serializedForm.counts = new int[size];
        int i = 0;
        for (QRh qRh : entrySet()) {
            serializedForm.elements[i] = qRh.A01();
            serializedForm.counts[i] = qRh.A00();
            i++;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
