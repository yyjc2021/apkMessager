package p000X;

import com.google.common.collect.Multiset;

/* loaded from: classes10.dex */
public abstract class POe<E> extends C4HQ<Multiset.Entry<E>> {
    private InterfaceC83833ut A00() {
        if (this instanceof POZ) {
            return ((POZ) this).A00;
        }
        POY poy = (POY) this;
        return poy instanceof C51921PNd ? ((C51921PNd) poy).A00 : poy.A00;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        A00().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (!(o instanceof QRh)) {
            return false;
        }
        QRh qRh = (QRh) o;
        return qRh.A00() > 0 && A00().AIk(qRh.A01()) == qRh.A00();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object object) {
        if (!(object instanceof QRh)) {
            return false;
        }
        QRh qRh = (QRh) object;
        Object objA01 = qRh.A01();
        int iA00 = qRh.A00();
        if (iA00 != 0) {
            return A00().Cxu(iA00, objA01);
        }
        return false;
    }
}
