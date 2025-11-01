package p000X;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public final class SLj extends C4N2 {
    public Object A00;
    public final InterfaceC164817mo A01;
    public final C1281761v A02;
    public final C4CM A03;
    public final Runnable A04;
    public final AtomicBoolean A05;

    public SLj(C1279360w c1279360w, C4N1 c4n1) {
        Context context;
        C1281761v c1281761v = new C1281761v();
        C4CM c4cmA02 = AbstractC29461Jl.A02();
        C84213vm c84213vm = C84213vm.A06;
        C4N1 c4n12 = c1279360w.A01;
        synchronized (c4n1) {
            if (!c4n1.A01 && (context = c4n1.A00) != null) {
                Map mapA08 = c4n1.A08(context);
                Map mapA082 = c4n12.A08(c4n1.A00);
                synchronized (c4n1) {
                    c4n1.A01 = true;
                    C4N1.A00(c4n1, mapA08, false);
                    C4N1.A00(c4n1, mapA082, false);
                }
            }
        }
        InterfaceC164817mo interfaceC164817mo = (InterfaceC164817mo) c84213vm.A04.A03(c1279360w, c4n1).A00;
        super(c1279360w, c1281761v, c4cmA02);
        this.A05 = new AtomicBoolean();
        this.A04 = new RunnableC59613Tts(this);
        this.A01 = interfaceC164817mo;
        this.A02 = c1281761v;
        this.A03 = c4cmA02;
        interfaceC164817mo.D1s(new C59176Tje(this));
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
                        if (obj == objA02) {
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
