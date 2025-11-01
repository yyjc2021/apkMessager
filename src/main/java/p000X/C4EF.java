package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.4EF */
/* loaded from: classes3.dex */
public abstract class C4EF implements InterfaceC877346o {
    public boolean A00;

    @NeverInline
    private final void A02(Exception exc) {
        Class<?> cls = getClass();
        Object[] objArr = {exc};
        InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
        if (interfaceC17310kC.BYv(6)) {
            interfaceC17310kC.DMl(cls.getSimpleName(), String.format(null, "unhandled exception", objArr));
        }
    }

    public void A03() {
        C4L0 c4l0 = (C4L0) this;
        boolean z = c4l0 instanceof C46E;
        C4L0 c4l02 = c4l0;
        if (z) {
            C46E c46e = (C46E) c4l0;
            C46E.A01(c46e, true);
            c4l02 = c46e;
        }
        c4l02.A00.BtI();
    }

    public void A04(float f) {
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Object obj, int i) throws IOException {
        C870142y c870142y = (C870142y) this;
        C2CF c2cf = (C2CF) obj;
        C4Hb c4Hb = c870142y.A02;
        C46J c46j = (C46J) c4Hb;
        InterfaceC90394Jt interfaceC90394Jt = c46j.A05;
        interfaceC90394Jt.CMi(c4Hb, "DiskCacheWriteProducer");
        if ((!((i & 1) == 1)) || c2cf == null || (i & 10) != 0) {
            interfaceC90394Jt.CMg(c4Hb, "DiskCacheWriteProducer", null);
        } else {
            C2CF.A03(c2cf);
            if (c2cf.A07 != C2Da.A02) {
                C2CD c2cd = c46j.A07;
                InterfaceC90034Hy interfaceC90034HyAm0 = c870142y.A01.Am0(c2cd, c46j.A08);
                Object obj2 = c870142y.A00.get();
                C24750yX.A0C(obj2);
                C4K8 c4k8 = (C4K8) obj2;
                C52292Tj c52292TjA00 = AbstractC53002Ya.A00(c4k8.BEQ(), c4k8.Axj(), c2cd, c4k8.Akw());
                if (c52292TjA00 == null) {
                    interfaceC90394Jt.CMe(c4Hb, "DiskCacheWriteProducer", new C62182ro(AbstractC10760Rg.A0V(C18M.A00(749), c2cd.A0D.ordinal())), null);
                } else {
                    C24750yX.A0F(interfaceC90034HyAm0);
                    c52292TjA00.A08(interfaceC90034HyAm0, c2cf);
                    interfaceC90394Jt.CMg(c4Hb, "DiskCacheWriteProducer", null);
                }
            }
        }
        ((C4L0) c870142y).A00.CHQ(c2cf, i);
    }

    public void A06(Throwable th) {
        C4L0 c4l0;
        C4L0 c4l02 = (C4L0) this;
        if (c4l02 instanceof C46E) {
            C46E c46e = (C46E) c4l02;
            C24750yX.A0G(th, 0);
            C46E.A01(c46e, true);
            c4l0 = c46e;
        } else {
            C24750yX.A0G(th, 0);
            c4l0 = c4l02;
        }
        c4l0.A00.onFailure(th);
    }

    @Override // p000X.InterfaceC877346o
    public synchronized void BtI() {
        if (!this.A00) {
            this.A00 = true;
            try {
                A03();
            } catch (Exception e) {
                A02(e);
            }
        }
    }

    @Override // p000X.InterfaceC877346o
    public synchronized void CHQ(Object obj, int i) {
        if (!this.A00) {
            this.A00 = (i & 1) == 1;
            try {
                A05(obj, i);
            } catch (Exception e) {
                A02(e);
            }
        }
    }

    @Override // p000X.InterfaceC877346o
    public synchronized void CMz(float f) {
        if (!this.A00) {
            try {
                A04(f);
            } catch (Exception e) {
                A02(e);
            }
        }
    }

    @Override // p000X.InterfaceC877346o
    public synchronized void onFailure(Throwable th) {
        if (!this.A00) {
            this.A00 = true;
            if (th == null) {
                try {
                    th = new Throwable("null throwable");
                } catch (Exception e) {
                    A02(e);
                }
            }
            A06(th);
        }
    }
}
