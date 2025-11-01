package p000X;

/* renamed from: X.R6f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54447R6f implements InterfaceC55685Rmm {

    /* renamed from: $t */
    public final int f3170$t;
    public final Object A00;

    public C54447R6f(Object obj, int i) {
        this.f3170$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55685Rmm
    public final void onFrameAvailable() {
        InterfaceC55934Rsl interfaceC55934Rsl;
        switch (this.f3170$t) {
            case 0:
                ((InterfaceC55984Rtl) this.A00).Cpu(null);
                break;
            case 1:
                interfaceC55934Rsl = ((C52730PsO) this.A00).A0I;
                interfaceC55934Rsl.onFrameAvailable();
                break;
            case 2:
                interfaceC55934Rsl = ((C51775P2g) this.A00).A0U;
                if (interfaceC55934Rsl == null) {
                }
                interfaceC55934Rsl.onFrameAvailable();
                break;
            case 3:
                interfaceC55934Rsl = ((C51774P2f) this.A00).A0R;
                if (interfaceC55934Rsl == null) {
                }
                interfaceC55934Rsl.onFrameAvailable();
                break;
            default:
                InterfaceC55984Rtl interfaceC55984Rtl = ((C52786PtM) this.A00).A02;
                if (interfaceC55984Rtl != null) {
                    interfaceC55984Rtl.Cpv(null, null, true);
                    break;
                }
                break;
        }
    }
}
