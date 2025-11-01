package p000X;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KSX implements Runnable {
    public static final String __redex_internal_original_name = "PaymentBannerCountdownManager$1";
    public final /* synthetic */ C41677Jlc A00;

    public KSX(C41677Jlc c41677Jlc) {
        this.A00 = c41677Jlc;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41677Jlc c41677Jlc = this.A00;
        Iterator it = c41677Jlc.A01.iterator();
        while (it.hasNext()) {
            KFP kfp = (KFP) ((InterfaceC44121KrR) it.next());
            C41681s6 c41681s6 = kfp.A00;
            J82 j82 = kfp.A03;
            JOC joc = kfp.A01;
            C41677Jlc c41677Jlc2 = kfp.A02;
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{j82, joc, c41677Jlc2}, 0), "updateState:PaymentInvoiceBannerWithCountdownComponent.onTimerTick");
            }
        }
        C41677Jlc.A00(c41677Jlc);
    }
}
