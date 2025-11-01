package p000X;

import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import java.util.Arrays;

/* renamed from: X.3jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77853jY {
    public int A00;
    public AbstractC88674Bj[] A01;
    public int A02;

    public void A00(AbstractC88674Bj abstractC88674Bj) {
        AbstractC88674Bj[] abstractC88674BjArr;
        int i = this.A00;
        int i2 = this.A02;
        if (i < i2) {
            AbstractC88674Bj[] abstractC88674BjArr2 = this.A01;
            this.A00 = i + 1;
            abstractC88674BjArr2[i] = abstractC88674Bj;
            return;
        }
        AbstractC88674Bj[] abstractC88674BjArr3 = this.A01;
        if (abstractC88674BjArr3 == null) {
            this.A02 = 10;
            abstractC88674BjArr = new AbstractC88674Bj[10];
        } else {
            int iMin = i2 + Math.min(ProcessErrorMonitorANRDetector.START_DELAY_MS, Math.max(20, i2 >> 1));
            this.A02 = iMin;
            abstractC88674BjArr = (AbstractC88674Bj[]) Arrays.copyOf(abstractC88674BjArr3, iMin);
        }
        this.A01 = abstractC88674BjArr;
        int i3 = this.A00;
        this.A00 = i3 + 1;
        abstractC88674BjArr[i3] = abstractC88674Bj;
    }
}
