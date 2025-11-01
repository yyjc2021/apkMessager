package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TxD implements Iterator, C0SI {
    public int A00;
    public Object A01 = TKJ.A00;
    public boolean A02;
    public int A03;
    public Object A04;
    public final U01 A05;

    public TxD(Object obj, U01 u01) {
        this.A04 = obj;
        this.A05 = u01;
        this.A00 = u01.A02.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C58389TCp next() {
        U01 u01 = this.A05;
        if (u01.A02.A00 != this.A00) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A04;
        this.A01 = obj;
        this.A02 = true;
        this.A03++;
        V v = u01.A02.get(obj);
        if (v != 0) {
            C58389TCp c58389TCp = (C58389TCp) v;
            this.A04 = c58389TCp.A00;
            return c58389TCp;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Hash code of a key (");
        sbA0k.append(this.A04);
        throw new ConcurrentModificationException(AnonymousClass001.A0e(") has changed after it was added to the persistent map.", sbA0k));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A03 < this.A05.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.A02) {
            throw new IllegalStateException();
        }
        U01 u01 = this.A05;
        C07260Aa.A02(u01).remove(this.A01);
        this.A01 = null;
        this.A02 = false;
        this.A00 = u01.A02.A00;
        this.A03--;
    }
}
