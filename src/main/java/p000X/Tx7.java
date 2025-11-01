package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class Tx7 implements Iterator, C0SI {
    public Object A00;
    public Map A01;
    public int A02;

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02 < this.A01.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A00;
        this.A02++;
        Object obj2 = this.A01.get(obj);
        if (obj2 != null) {
            this.A00 = ((TBZ) obj2).A00;
            return obj;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Hash code of an element (");
        sbA0k.append(obj);
        throw new ConcurrentModificationException(AnonymousClass001.A0e(") has changed after it was added to the persistent set.", sbA0k));
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
