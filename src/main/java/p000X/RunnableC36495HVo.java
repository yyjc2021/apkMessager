package p000X;

import java.util.concurrent.CancellationException;

/* renamed from: X.HVo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36495HVo implements Runnable {
    public static final String __redex_internal_original_name = "Task$15";
    public final /* synthetic */ C64752wX A00;
    public final /* synthetic */ InterfaceC75533dD A01;
    public final /* synthetic */ C53032Yd A02;
    public final /* synthetic */ C54082b7 A03;

    public RunnableC36495HVo(C64752wX c64752wX, InterfaceC75533dD interfaceC75533dD, C53032Yd c53032Yd, C54082b7 c54082b7) {
        this.A00 = c64752wX;
        this.A03 = c54082b7;
        this.A01 = interfaceC75533dD;
        this.A02 = c53032Yd;
    }

    @Override // java.lang.Runnable
    public void run() {
        C64752wX c64752wX = this.A00;
        if (c64752wX != null && c64752wX.A00.A00()) {
            this.A03.A00();
            return;
        }
        try {
            C53032Yd c53032Yd = (C53032Yd) this.A01.DEs(this.A02);
            if (c53032Yd == null) {
                this.A03.A02(null);
            } else {
                c53032Yd.A05(new C36496HVp(this, 0));
            }
        } catch (CancellationException unused) {
            this.A03.A00();
        } catch (Exception e) {
            this.A03.A01(e);
        }
    }
}
