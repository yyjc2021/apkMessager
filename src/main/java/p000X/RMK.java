package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RMK implements Runnable {
    public static final String __redex_internal_original_name = "OneCameraViewCoordinator$start$1";
    public final /* synthetic */ R4G A00;

    public RMK(R4G r4g) {
        this.A00 = r4g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4G r4g = this.A00;
        if (AbstractC50864Ofz.A05(r4g.A01) != 0) {
            r4g.A03.BtU();
            return;
        }
        C0M4 c0m4 = r4g.A05;
        ((InterfaceC22260Aig) c0m4.get()).D43(new R4N(r4g));
        C0K4 c0k4 = r4g.A07;
        ((C52886Pv8) c0k4.getValue()).A00.AHj(null);
        InterfaceC56169Rx8 interfaceC56169Rx8A01 = ((C52886Pv8) c0k4.getValue()).A01(InterfaceC56164Rx3.A00);
        C24750yX.A0C(interfaceC56169Rx8A01);
        List listAlF = ((InterfaceC22260Aig) c0m4.get()).AlF();
        C24750yX.A0G(listAlF, 0);
        InterfaceC56148Rwn interfaceC56148Rwn = ((P3I) ((InterfaceC56164Rx3) interfaceC56169Rx8A01)).A00;
        if (interfaceC56148Rwn != null) {
            interfaceC56148Rwn.CzU(listAlF);
        }
        QRk qRk = r4g.A04;
        qRk.A00();
        qRk.A02(r4g.A00);
        ((InterfaceC22260Aig) c0m4.get()).Cl9();
        ((InterfaceC22260Aig) c0m4.get()).Bsu();
    }
}
