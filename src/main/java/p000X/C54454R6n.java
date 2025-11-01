package p000X;

import android.os.Handler;

/* renamed from: X.R6n, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54454R6n implements InterfaceC55686Rmn {

    /* renamed from: $t */
    public final int f3172$t;
    public final Object A00;

    public C54454R6n(Object obj, int i) {
        this.f3172$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // p000X.InterfaceC55686Rmn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Cpw() {
        Handler handler;
        Runnable runnableC54747RLr;
        InterfaceC55934Rsl interfaceC55934Rsl;
        switch (this.f3172$t) {
            case 0:
                OxR oxR = (OxR) this.A00;
                if (oxR.A0C || oxR.A00 < 4) {
                    handler = oxR.A01;
                    runnableC54747RLr = new RunnableC54742RLm(oxR);
                    handler.post(runnableC54747RLr);
                    return;
                } else {
                    InterfaceC55934Rsl interfaceC55934Rsl2 = oxR.A07;
                    if (interfaceC55934Rsl2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC55934Rsl2.C6u();
                    interfaceC55934Rsl2.stop();
                    return;
                }
            case 1:
                C52730PsO c52730PsO = (C52730PsO) this.A00;
                handler = ((C51665OxI) ((InterfaceC56149Rwo) c52730PsO.A09.AfJ(InterfaceC56149Rwo.A01))).A01;
                runnableC54747RLr = new RunnableC54747RLr(c52730PsO);
                handler.post(runnableC54747RLr);
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                C51775P2g c51775P2g = (C51775P2g) this.A00;
                c51775P2g.A08.Cpx();
                interfaceC55934Rsl = c51775P2g.A0U;
                if (interfaceC55934Rsl == null) {
                    interfaceC55934Rsl.C6u();
                    return;
                }
                return;
            case 5:
                C51774P2f c51774P2f = (C51774P2f) this.A00;
                c51774P2f.A09.Cpx();
                interfaceC55934Rsl = c51774P2f.A0R;
                if (interfaceC55934Rsl == null) {
                }
                break;
        }
    }
}
