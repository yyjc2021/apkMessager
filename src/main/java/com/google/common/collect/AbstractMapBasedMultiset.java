package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import p000X.AbstractC51025Oij;
import p000X.AbstractC53954Qjm;
import p000X.C1284763i;
import p000X.C1TD;
import p000X.C51926POa;
import p000X.QTY;

/* loaded from: classes10.dex */
public abstract class AbstractMapBasedMultiset<E> extends AbstractC51025Oij<E> implements Serializable {
    public static final long serialVersionUID = 0;
    public transient long A00;
    public transient C1284763i A01;

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        this.A01 = A07();
        for (int i2 = 0; i2 < i; i2++) {
            A06(stream.readObject(), stream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        AbstractC53954Qjm.A03(this, stream);
    }

    public C1284763i A07() {
        if (this instanceof LinkedHashMultiset) {
            C51926POa c51926POa = new C51926POa();
            c51926POa.A09(3);
            return c51926POa;
        }
        C1284763i c1284763i = new C1284763i();
        c1284763i.A09(3);
        return c1284763i;
    }

    @Override // p000X.InterfaceC83833ut
    public final int AIk(Object element) {
        C1284763i c1284763i = this.A01;
        int iA06 = c1284763i.A06(element);
        if (iA06 == -1) {
            return 0;
        }
        return c1284763i.A03[iA06];
    }

    @Override // p000X.AbstractC51025Oij, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.A01.A07();
        this.A00 = 0L;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, p000X.InterfaceC83833ut
    public final Iterator iterator() {
        return QTY.A00(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, p000X.InterfaceC83833ut
    public final int size() {
        return C1TD.A01(this.A00);
    }
}
