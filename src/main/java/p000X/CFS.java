package p000X;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class CFS extends AH6 {
    public int A00;
    public final /* synthetic */ CFT A01;

    public CFS(CFT cft) {
        this.A01 = cft;
    }

    @Override // p000X.AH6
    public void A01(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            CFT cft = this.A01;
            Handler handler = cft.A00;
            if (handler != null) {
                HTZ htz = cft.A05;
                handler.removeCallbacksAndMessages(htz);
                handler.postAtTime(new RunnableC28686Df9(cft, i), htz, 0L);
            } else {
                AH6 ah6 = cft.A03;
                if (ah6 != null) {
                    ah6.A00();
                }
            }
        }
    }
}
