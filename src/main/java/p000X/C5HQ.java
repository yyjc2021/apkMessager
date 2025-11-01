package p000X;

/* renamed from: X.5HQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5HQ {
    public final /* synthetic */ C1070150w A00;
    public final /* synthetic */ C30421Nt A01;

    public C5HQ(C1070150w c1070150w, C30421Nt c30421Nt) {
        this.A01 = c30421Nt;
        this.A00 = c1070150w;
    }

    public void A00() {
        C1070150w c1070150w = this.A00;
        c1070150w.A00 = true;
        C30431Nu c30431Nu = this.A01.A01;
        synchronized (c30431Nu.A02) {
            C30441Nv c30441Nv = c30431Nu.A00;
            C30441Nv c30441Nv2 = c30431Nu.A01;
            if (c30441Nv == c30441Nv2) {
                c30441Nv2 = new C30441Nv(c30441Nv);
                c30431Nu.A01 = c30441Nv2;
                c30431Nu.A00 = null;
            }
            c30441Nv2.A00.remove(c1070150w);
        }
    }
}
