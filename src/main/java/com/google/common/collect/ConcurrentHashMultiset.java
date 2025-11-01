package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC29301Ir;
import p000X.AbstractC51025Oij;
import p000X.AnonymousClass272;
import p000X.C18O;
import p000X.C1TD;
import p000X.QCC;
import p000X.QRh;
import p000X.QTY;

/* loaded from: classes10.dex */
public final class ConcurrentHashMultiset<E> extends AbstractC51025Oij<E> implements Serializable {
    public static final long serialVersionUID = 1;
    public transient ConcurrentMap A00;

    /* JADX WARN: Multi-variable type inference failed */
    private ArrayList A00() {
        ArrayList arrayListA01 = AbstractC29301Ir.A01(size());
        for (QRh qRh : entrySet()) {
            Object objA01 = qRh.A01();
            for (int iA00 = qRh.A00(); iA00 > 0; iA00--) {
                arrayListA01.add(objA01);
            }
        }
        return arrayListA01;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        object.getClass();
        QCC.A00.A00(this, object);
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.A00);
    }

    @Override // p000X.InterfaceC83833ut
    public int AIk(Object element) {
        AtomicInteger atomicInteger = (AtomicInteger) AnonymousClass272.A03(element, this.A00);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.A00.clear();
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, p000X.InterfaceC83833ut
    public Iterator iterator() {
        return QTY.A00(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public int size() {
        long j = 0;
        while (C18O.A0u(this.A00).hasNext()) {
            j += ((AtomicInteger) r4.next()).get();
        }
        return C1TD.A01(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] array) {
        return A00().toArray(array);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return A00().toArray();
    }
}
