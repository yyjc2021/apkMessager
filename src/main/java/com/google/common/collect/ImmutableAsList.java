package com.google.common.collect;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class ImmutableAsList<E> extends ImmutableList<E> {

    public class SerializedForm implements Serializable {
        public static final long serialVersionUID = 0;
        public ImmutableCollection collection;

        public Object readResolve() {
            return this.collection.asList();
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean A0I() {
        return A0K().A0I();
    }

    public abstract ImmutableCollection A0K();

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object target) {
        return A0K().contains(target);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return A0K().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return A0K().size();
    }

    @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        ImmutableCollection immutableCollectionA0K = A0K();
        SerializedForm serializedForm = new SerializedForm();
        serializedForm.collection = immutableCollectionA0K;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return serializedForm;
    }
}
