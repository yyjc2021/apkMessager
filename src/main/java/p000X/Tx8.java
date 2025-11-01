package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class Tx8 implements Iterator, C0SI {
    public int A00;
    public Object A01;
    public Map A02;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A02.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A01;
        this.A00++;
        Object obj2 = this.A02.get(obj);
        if (obj2 != null) {
            this.A01 = ((TCJ) obj2).A00;
            return obj;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Hash code of an element (");
        sbA0k.append(obj);
        throw new ConcurrentModificationException(AnonymousClass001.A0e(") has changed after it was added to the persistent set.", sbA0k));
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!(this instanceof U5X)) {
            throw AnonymousClass002.A0B();
        }
        U5X u5x = (U5X) this;
        if (!u5x.A03) {
            throw new IllegalStateException();
        }
        U05 u05 = u5x.A02;
        C07260Aa.A00(u05).remove(u5x.A01);
        u5x.A01 = null;
        u5x.A03 = false;
        u5x.A00 = u05.A02.A00;
        ((Tx8) u5x).A00--;
    }
}
