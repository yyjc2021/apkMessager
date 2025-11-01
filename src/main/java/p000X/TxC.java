package p000X;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TxC implements Iterator, C0SI {
    public Object A00;
    public Map A01;
    public int A02;

    public static TxC A00(C59921Tzu c59921Tzu) {
        Object obj = c59921Tzu.A00;
        C59920Tzt c59920Tzt = c59921Tzu.A02;
        C24750yX.A0G(c59920Tzt, 2);
        TxC txC = new TxC();
        txC.A00 = obj;
        txC.A01 = c59920Tzt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return txC;
    }

    @Override // java.util.Iterator
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public C58389TCp next() {
        if (!hasNext()) {
            throw AnonymousClass001.A14();
        }
        Object obj = this.A01.get(this.A00);
        if (obj != null) {
            C58389TCp c58389TCp = (C58389TCp) obj;
            this.A02++;
            this.A00 = c58389TCp.A00;
            return c58389TCp;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Hash code of a key (");
        sbA0k.append(this.A00);
        throw new ConcurrentModificationException(AnonymousClass001.A0e(") has changed after it was added to the persistent map.", sbA0k));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A02 < this.A01.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass002.A0B();
    }
}
