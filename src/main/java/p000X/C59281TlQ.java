package p000X;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.TlQ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59281TlQ implements U8U, UAN {
    public InterfaceC78003jp A00;
    public U8Y A01;
    public C30441Nv A02;
    public TCD A03;
    public AtomicReference A04;
    public int A05;

    @Override // p000X.UAN
    public void A3g(InterfaceC60128U9s interfaceC60128U9s, Object obj) {
        int i;
        if (this.A00 == null) {
            throw AnonymousClass001.A0T("setOuterStore must be called before the first dispatch");
        }
        if (this.A05 == 0) {
            this.A04.set(Thread.currentThread());
        }
        this.A05++;
        try {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                U8a u8a = (U8a) it.next();
                U8Y u8y = this.A01;
                if (u8y != null) {
                    u8y.Ct3(this.A00, new RunnableC59714Tw3(u8a, this, obj));
                } else {
                    C59280TlP c59280TlP = new C59280TlP();
                    c59280TlP.A00 = this;
                    u8a.BnR(c59280TlP, obj);
                }
            }
            interfaceC60128U9s.accept(obj);
            while (true) {
                if (i + (-1) != 0) {
                    return;
                }
                TCD tcd = this.A03;
                C58383TCj c58383TCj = tcd.A00;
                if (c58383TCj == null) {
                    this.A04.set(null);
                    return;
                }
                this.A05 = 1;
                InterfaceC78003jp interfaceC78003jp = this.A00;
                C58383TCj c58383TCj2 = c58383TCj.A00;
                tcd.A00 = c58383TCj2;
                if (c58383TCj2 == null) {
                    tcd.A01 = null;
                }
                interfaceC78003jp.AOu(c58383TCj.A01);
            }
        } finally {
            this.A05--;
        }
    }

    @Override // p000X.U8U
    public void AOu(Object obj) {
        if (this.A04.get() != Thread.currentThread()) {
            this.A00.AOu(obj);
            return;
        }
        TCD tcd = this.A03;
        C58383TCj c58383TCj = new C58383TCj(tcd, obj);
        C58383TCj c58383TCj2 = tcd.A01;
        if (c58383TCj2 == null) {
            tcd.A01 = c58383TCj;
            tcd.A00 = c58383TCj;
        } else {
            c58383TCj2.A00 = c58383TCj;
            tcd.A01 = c58383TCj;
        }
    }

    @Override // p000X.UAN
    public void BxT(InterfaceC78003jp interfaceC78003jp) {
    }

    @Override // p000X.UAN
    public void CXA() {
        this.A02.A00.clear();
    }
}
