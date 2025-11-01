package p000X;

/* renamed from: X.1Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30431Nu {
    public C30441Nv A00;
    public C30441Nv A01;
    public final Object A02 = new Object();

    public C30431Nu() {
        C30441Nv c30441Nv = new C30441Nv();
        this.A01 = c30441Nv;
        this.A00 = c30441Nv;
    }

    public void A00(Object obj) {
        synchronized (this.A02) {
            C30441Nv c30441Nv = this.A00;
            C30441Nv c30441Nv2 = this.A01;
            if (c30441Nv == c30441Nv2) {
                c30441Nv2 = new C30441Nv(c30441Nv);
                this.A01 = c30441Nv2;
                this.A00 = null;
            }
            c30441Nv2.A00(obj);
        }
    }
}
