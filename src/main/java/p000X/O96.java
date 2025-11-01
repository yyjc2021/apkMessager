package p000X;

import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class O96 implements Runnable {
    public static final String __redex_internal_original_name = "LogsManager$storeLogsToFile$1";
    public final /* synthetic */ NP0 A00;

    public O96(NP0 np0) {
        this.A00 = np0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        NP0 np0 = this.A00;
        NP0 np02 = NP0.A09;
        InterfaceC55720RnL interfaceC55720RnL = np0.A02;
        if (interfaceC55720RnL == null) {
            str = "clock";
        } else {
            long jAMU = interfaceC55720RnL.AMU() - np0.A00;
            str = "storeLogsScheduler";
            C46880MUe c46880MUe = np0.A03;
            if (jAMU < 15000) {
                if (c46880MUe != null) {
                    if (c46880MUe.A04.incrementAndGet() < 5 || !AbstractC44812L6r.A1Y(c46880MUe.A03)) {
                        return;
                    }
                    c46880MUe.A02.execute(new O98(c46880MUe));
                    return;
                }
            } else if (c46880MUe != null) {
                if (AbstractC44812L6r.A1Y(c46880MUe.A03)) {
                    c46880MUe.A02.schedule(new O97(c46880MUe), c46880MUe.A00, TimeUnit.MILLISECONDS);
                    return;
                }
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
