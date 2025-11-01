package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.6M9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6M9 implements InterfaceC164067lW {
    public InterfaceC164067lW A00;
    public InterfaceC56110RwA A01;
    public boolean A03;
    public final InterfaceC161737hb A05;
    public final C6MA A06;
    public boolean A02 = true;
    public boolean A04 = AbstractC116625dy.A02(EnumC116615dx.A1i);

    public C6M9(InterfaceC111315Jt interfaceC111315Jt, InterfaceC161737hb interfaceC161737hb) {
        this.A05 = interfaceC161737hb;
        this.A06 = new C6MA(interfaceC111315Jt);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A00(boolean z) {
        C6MA c6ma;
        C6K1 c6k1B61;
        InterfaceC56110RwA interfaceC56110RwA = this.A01;
        if (interfaceC56110RwA == null || interfaceC56110RwA.BX2() || (!this.A01.BaO() && (z || this.A01.BRm()))) {
            this.A02 = true;
            if (this.A03) {
                this.A06.A00();
            }
        } else {
            InterfaceC164067lW interfaceC164067lW = this.A00;
            AbstractC116205dI.A01(interfaceC164067lW);
            long jB6f = interfaceC164067lW.B6f();
            if (this.A02) {
                C6MA c6ma2 = this.A06;
                if (jB6f < c6ma2.B6f()) {
                    c6ma2.A01();
                } else {
                    this.A02 = false;
                    if (this.A03) {
                        c6ma2.A00();
                    }
                    c6ma = this.A06;
                    c6ma.A02(jB6f);
                    c6k1B61 = interfaceC164067lW.B61();
                    if (!c6k1B61.equals(c6ma.A00)) {
                        c6ma.D2u(c6k1B61);
                        this.A05.CKc(c6k1B61);
                    }
                }
            } else {
                c6ma = this.A06;
                c6ma.A02(jB6f);
                c6k1B61 = interfaceC164067lW.B61();
                if (!c6k1B61.equals(c6ma.A00)) {
                }
            }
        }
        return B6f();
    }

    public void A01(InterfaceC56110RwA interfaceC56110RwA) throws Ot0 {
        InterfaceC164067lW interfaceC164067lW;
        InterfaceC164067lW interfaceC164067lWAyN = interfaceC56110RwA.AyN();
        if (interfaceC164067lWAyN == null || interfaceC164067lWAyN == (interfaceC164067lW = this.A00)) {
            return;
        }
        if (interfaceC164067lW != null) {
            throw Ot0.A02(AnonymousClass001.A0P("Multiple renderer media clocks enabled."), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        }
        this.A00 = interfaceC164067lWAyN;
        this.A01 = interfaceC56110RwA;
        interfaceC164067lWAyN.D2u(this.A06.A00);
    }

    @Override // p000X.InterfaceC164067lW
    public C6K1 B61() {
        InterfaceC164067lW interfaceC164067lW = this.A00;
        return interfaceC164067lW != null ? interfaceC164067lW.B61() : this.A06.A00;
    }

    @Override // p000X.InterfaceC164067lW
    public long B6f() {
        if (this.A02) {
            return this.A06.B6f();
        }
        InterfaceC164067lW interfaceC164067lW = this.A00;
        if (interfaceC164067lW != null) {
            return interfaceC164067lW.B6f();
        }
        AbstractC116205dI.A01(interfaceC164067lW);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164067lW
    public void D2u(C6K1 c6k1) {
        InterfaceC164067lW interfaceC164067lW = this.A00;
        if (interfaceC164067lW != null) {
            interfaceC164067lW.D2u(c6k1);
            c6k1 = this.A00.B61();
        }
        this.A06.D2u(c6k1);
        if (this.A04) {
            this.A05.CKc(c6k1);
        }
    }
}
