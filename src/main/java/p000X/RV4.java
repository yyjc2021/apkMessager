package p000X;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RV4 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$saveFrameWithOpenGlCleanupEnabled$1$1";
    public final /* synthetic */ RBR A00;
    public final /* synthetic */ ArrayList A01;
    public final /* synthetic */ CountDownLatch A02;
    public final /* synthetic */ Bitmap[] A03;

    public RV4(RBR rbr, ArrayList arrayList, CountDownLatch countDownLatch, Bitmap[] bitmapArr) {
        this.A03 = bitmapArr;
        this.A00 = rbr;
        this.A01 = arrayList;
        this.A02 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                Bitmap[] bitmapArr = this.A03;
                RBR rbr = this.A00;
                int i = rbr.A05;
                if (i <= 0) {
                    i = rbr.A0G.A0C;
                }
                int i2 = rbr.A03;
                if (i2 <= 0) {
                    i2 = rbr.A0G.A0A;
                }
                bitmapArr[0] = Q8T.A00(i, i2);
            } catch (Exception e) {
                this.A01.add(e);
            }
        } finally {
            this.A02.countDown();
        }
    }
}
