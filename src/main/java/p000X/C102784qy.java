package p000X;

import java.util.List;

/* renamed from: X.4qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102784qy implements OZY {
    public final OZY A00;
    public final Object A01 = new Object();

    public C102784qy(OZY ozy) {
        this.A00 = ozy;
    }

    @Override // p000X.OZY
    public boolean AI1(C103674t1 c103674t1) {
        boolean zAI1;
        synchronized (this.A01) {
            zAI1 = this.A00.AI1(c103674t1);
        }
        return zAI1;
    }

    @Override // p000X.OZY
    public C5KQ Cnx(C103674t1 c103674t1) {
        C5KQ c5kqCnx;
        C24750yX.A0G(c103674t1, 0);
        synchronized (this.A01) {
            c5kqCnx = this.A00.Cnx(c103674t1);
        }
        return c5kqCnx;
    }

    @Override // p000X.OZY
    public List Cny(String str) {
        List listCny;
        C24750yX.A0G(str, 0);
        synchronized (this.A01) {
            listCny = this.A00.Cny(str);
        }
        return listCny;
    }

    @Override // p000X.OZY
    public C5KQ DFN(C103674t1 c103674t1) {
        C5KQ c5kqDFN;
        synchronized (this.A01) {
            c5kqDFN = this.A00.DFN(c103674t1);
        }
        return c5kqDFN;
    }
}
