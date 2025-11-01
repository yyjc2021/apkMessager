package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Enum;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import p000X.C4GG;
import p000X.C678937q;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ImmutableEnumSet<E extends Enum<E>> extends ImmutableSet<E> {
    public transient EnumSet A00;
    public transient int A01;

    public class EnumSerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public EnumSet delegate;

        public Object readResolve() {
            EnumSet<E> enumSetClone = this.delegate.clone();
            ImmutableEnumSet immutableEnumSet = new ImmutableEnumSet();
            immutableEnumSet.A00 = enumSetClone;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return immutableEnumSet;
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object object) {
        return this.A00.contains(object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        if (collection instanceof ImmutableEnumSet) {
            collection = ((ImmutableEnumSet) collection).A00;
        }
        return this.A00.containsAll(collection);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof ImmutableEnumSet) {
            object = ((ImmutableEnumSet) object).A00;
        }
        return this.A00.equals(object);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        int i = this.A01;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.A00.hashCode();
        this.A01 = iHashCode;
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public C4GG iterator() {
        Iterator it = this.A00.iterator();
        Preconditions.checkNotNull(it);
        return it instanceof C4GG ? (C4GG) it : new C678937q(it);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.A00.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return this.A00.toString();
    }

    @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        EnumSet enumSet = this.A00;
        EnumSerializedForm enumSerializedForm = new EnumSerializedForm();
        enumSerializedForm.delegate = enumSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return enumSerializedForm;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
