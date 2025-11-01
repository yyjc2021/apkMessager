package p000X;

/* renamed from: X.4J4, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4J4 implements C47S {
    public final Object A01 = new Object();
    public volatile boolean A02 = false;
    public C0SN A00 = null;

    public final void A04() {
        boolean z = false;
        if (this.A02) {
            return;
        }
        synchronized (this.A01) {
            if (!this.A02) {
                z = true;
                this.A02 = true;
            }
        }
        if (z) {
            A06();
            C0SN c0sn = this.A00;
            if (c0sn != null) {
                int size = c0sn.size();
                for (int i = 0; i < size; i++) {
                    ((InterfaceC93274Yn) this.A00.A02[i]).Bm0(this);
                }
                this.A00 = null;
            }
        }
    }

    public final void A05(InterfaceC93274Yn interfaceC93274Yn) {
        boolean z;
        synchronized (this.A01) {
            if (this.A02) {
                z = true;
            } else {
                C0SN c0sn = this.A00;
                if (c0sn == null) {
                    c0sn = new C0SN(0);
                    this.A00 = c0sn;
                }
                c0sn.add(interfaceC93274Yn);
                z = false;
            }
        }
        if (z) {
            interfaceC93274Yn.Bm0(this);
        }
    }

    public void A06() {
        C4EB c4eb = ((C90774Ll) this).A02;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }

    @Override // p000X.C47S
    public final boolean BWW() {
        return this.A02;
    }
}
