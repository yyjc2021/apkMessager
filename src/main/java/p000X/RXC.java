package p000X;

import com.google.common.base.Preconditions;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RXC implements Iterator {
    public InterfaceC83833ut A00;
    public Iterator A01;
    public int A02;
    public int A03;
    public QRh A04;
    public boolean A05;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02 > 0 || this.A01.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        int iA00 = this.A02;
        if (iA00 == 0) {
            QRh qRh = (QRh) this.A01.next();
            this.A04 = qRh;
            iA00 = qRh.A00();
            this.A02 = iA00;
            this.A03 = iA00;
        }
        this.A02 = iA00 - 1;
        this.A05 = true;
        QRh qRh2 = this.A04;
        qRh2.getClass();
        return qRh2.A01();
    }

    @Override // java.util.Iterator
    public void remove() {
        Preconditions.checkState(this.A05, "no calls to next() since the last call to remove()");
        if (this.A03 == 1) {
            this.A01.remove();
        } else {
            InterfaceC83833ut interfaceC83833ut = this.A00;
            QRh qRh = this.A04;
            qRh.getClass();
            interfaceC83833ut.remove(qRh.A01());
        }
        this.A03--;
        this.A05 = false;
    }
}
