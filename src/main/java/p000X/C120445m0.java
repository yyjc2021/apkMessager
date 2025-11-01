package p000X;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120445m0 extends C4N2 implements InterfaceC163837l8 {
    public InterfaceC162807jP A00;
    public InterfaceC164817mo A01;
    public C1281761v A02;
    public AtomicBoolean A03;
    public AtomicInteger A04;
    public volatile Object A05;

    private void A01(Object obj) {
        if (this.A05 != obj) {
            this.A05 = obj;
            AtomicInteger atomicInteger = this.A04;
            int i = atomicInteger.get();
            if (i != 1) {
                boolean z = obj instanceof C112265Nr;
                if (!z || ((C112265Nr) obj).A02 == 2) {
                    int i2 = 1;
                    if (z) {
                        C112265Nr c112265Nr = (C112265Nr) obj;
                        if (!c112265Nr.A02(true) && c112265Nr.A01()) {
                            i2 = 3;
                        }
                    }
                    if (!atomicInteger.compareAndSet(i, i2) || this.A03.get()) {
                        return;
                    }
                    this.A00.CHV(i2);
                }
            }
        }
    }

    @Override // p000X.C4N2
    public void A05() {
        this.A03.set(true);
        this.A02.A03();
    }

    @Override // p000X.InterfaceC164817mo
    public boolean ATL(int i) {
        C1281761v c1281761v = this.A02;
        Object objA02 = c1281761v.A02();
        boolean zATL = this.A01.ATL(i);
        if (zATL) {
            c1281761v.A09(objA02);
        }
        return zATL;
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        this.A02.A08(obj);
        A01(obj);
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(Object obj) {
        if (obj != null) {
            this.A02.A08(obj);
            A01(obj);
        }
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
