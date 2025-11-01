package p000X;

import com.facebook.messaging.montage.model.MontageCard;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class HAY implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerUploadStatusController$pollingRunnable$1";
    public final /* synthetic */ C30311EHq A00;

    public HAY(C30311EHq c30311EHq) {
        this.A00 = c30311EHq;
    }

    @Override // java.lang.Runnable
    public void run() {
        C30311EHq c30311EHq = this.A00;
        C273418w.A0E(c30311EHq.A0A).execute(new HAX(c30311EHq));
        MontageCard montageCardA00 = C30311EHq.A00(c30311EHq);
        if (montageCardA00 == null || montageCardA00.A02 == 2 || c30311EHq.A03) {
            return;
        }
        AbstractC93754aD.A0z(c30311EHq.A07).schedule(this, 1000L, TimeUnit.MILLISECONDS);
    }
}
