package p000X;

/* loaded from: classes10.dex */
public final class RCO implements InterfaceC55944Rsv {
    public final /* synthetic */ C54015Qlr A00;

    public RCO(C54015Qlr c54015Qlr) {
        this.A00 = c54015Qlr;
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void BtM(Object obj) {
        C24750yX.A0G(obj, 0);
        C54015Qlr c54015Qlr = this.A00;
        synchronized (c54015Qlr) {
            if (c54015Qlr.A0B == C0RG.A01) {
                c54015Qlr.A0B = C0RG.A0C;
                InterfaceC50405ORe interfaceC50405ORe = c54015Qlr.A01;
                if (interfaceC50405ORe != null) {
                    c54015Qlr.A02.AE0(interfaceC50405ORe);
                    c54015Qlr.A01 = null;
                }
                c54015Qlr.A08.BtM(obj);
            }
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void C4a(Object obj) {
        Exception exc = (Exception) obj;
        C24750yX.A0G(exc, 0);
        C54015Qlr c54015Qlr = this.A00;
        synchronized (c54015Qlr) {
            if (c54015Qlr.A0B == C0RG.A01) {
                InterfaceC50405ORe interfaceC50405ORe = c54015Qlr.A01;
                if (interfaceC50405ORe != null) {
                    c54015Qlr.A02.AE0(interfaceC50405ORe);
                    c54015Qlr.A01 = null;
                }
                C54015Qlr.A03(c54015Qlr, exc);
            }
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public void CMr(float f) {
        C54015Qlr c54015Qlr = this.A00;
        synchronized (c54015Qlr) {
            if (c54015Qlr.A0B == C0RG.A01) {
                InterfaceC55944Rsv interfaceC55944Rsv = c54015Qlr.A08;
                if (f > 0.99f) {
                    f = 0.99f;
                }
                interfaceC55944Rsv.CMr(f);
            }
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public void onStart() {
        C54015Qlr c54015Qlr = this.A00;
        synchronized (c54015Qlr) {
            c54015Qlr.A0B = C0RG.A01;
            c54015Qlr.A08.onStart();
            C54015Qlr.A02(c54015Qlr);
        }
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        QPc qPc = (QPc) obj;
        C24750yX.A0G(qPc, 0);
        C54015Qlr c54015Qlr = this.A00;
        synchronized (c54015Qlr) {
            c54015Qlr.A09 = qPc;
            if (c54015Qlr.A0E.size() == c54015Qlr.A0D.size() && c54015Qlr.A09 != null) {
                C54015Qlr.A01(c54015Qlr);
            }
        }
    }
}
