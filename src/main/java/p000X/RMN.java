package p000X;

import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class RMN implements Runnable {
    public static final String __redex_internal_original_name = "CameraFeatures$1";
    public final /* synthetic */ C54057QnH A00;

    public RMN(C54057QnH c54057QnH) {
        this.A00 = c54057QnH;
    }

    @Override // java.lang.Runnable
    public void run() {
        C54057QnH c54057QnH = this.A00;
        synchronized (c54057QnH) {
            ExecutorService executorService = C54057QnH.A08;
            if (c54057QnH.A06 != null) {
                c54057QnH.A0D(false);
            }
            c54057QnH.A07 = false;
        }
    }
}
