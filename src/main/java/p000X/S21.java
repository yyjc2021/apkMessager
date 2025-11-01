package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class S21 extends C4N2 {
    public Object A00;
    public final InterfaceC164817mo A01;
    public final C1281761v A02;
    public final C4CM A03;
    public final Runnable A04;
    public final AtomicBoolean A05;
    public final U8N A06;

    public S21(InterfaceC164817mo interfaceC164817mo, C1279360w c1279360w, C1281761v c1281761v, C4CM c4cm, U8N u8n) {
        super(c1279360w, c1281761v, c4cm);
        this.A04 = new S2A(this);
        this.A05 = new AtomicBoolean();
        this.A01 = interfaceC164817mo;
        this.A06 = u8n;
        this.A02 = c1281761v;
        this.A03 = c4cm;
        interfaceC164817mo.D1s(new S22(this));
    }

    public static S21 A01(InterfaceC164817mo interfaceC164817mo, C1279360w c1279360w, U8N u8n) {
        return new S21(interfaceC164817mo, c1279360w, new C1281761v(), AbstractC29461Jl.A02(), u8n);
    }

    public static void A02(S21 s21) {
        Object obj;
        boolean z;
        s21.A05.set(false);
        synchronized (s21) {
            obj = s21.A00;
        }
        if (obj != null) {
            C1279160u.A00();
            try {
                Object objDFj = s21.A06.DFj(obj);
                synchronized (s21) {
                    z = obj == s21.A00;
                }
                if (z) {
                    s21.A02.A08(objDFj);
                }
            } finally {
                C1279160u.A00();
            }
        }
    }

    @Override // p000X.C4N2
    public void A05() {
        synchronized (this) {
            this.A00 = null;
        }
        this.A02.A03();
    }

    @Override // p000X.InterfaceC164817mo
    public boolean ATL(int i) {
        Object obj;
        boolean z;
        if (i != 0) {
            if (i == 1) {
                this.A02.A05();
                synchronized (this) {
                    this.A00 = null;
                }
            } else {
                if (i == 2) {
                    synchronized (this) {
                        obj = this.A00;
                    }
                    C1281761v c1281761v = this.A02;
                    Object objA02 = c1281761v.A02();
                    if (!this.A01.ATL(2)) {
                        return false;
                    }
                    synchronized (this) {
                        if (obj == this.A00) {
                            this.A00 = null;
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        return false;
                    }
                    c1281761v.A09(objA02);
                    return true;
                }
                if (i != 3 && i != 4) {
                    return false;
                }
            }
        }
        return this.A01.ATL(i);
    }

    @Override // p000X.InterfaceC164817mo
    public void CoH() {
        this.A02.A04();
    }

    @Override // p000X.InterfaceC164817mo
    public void Cp7(InterfaceC163837l8 interfaceC163837l8) {
        this.A02.A06(interfaceC163837l8);
    }

    @Override // p000X.InterfaceC164817mo
    public void D1s(InterfaceC163837l8 interfaceC163837l8) {
        this.A02.A07(interfaceC163837l8);
    }

    @Override // p000X.InterfaceC164817mo
    public boolean DHm(String str, Object obj) {
        return this.A01.DHm(str, obj);
    }
}
