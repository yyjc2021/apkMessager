package p000X;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RV3 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$saveFrameWithOpenGlCleanupDisabled$1$1";
    public final /* synthetic */ RBR A00;
    public final /* synthetic */ ArrayList A01;
    public final /* synthetic */ CountDownLatch A02;
    public final /* synthetic */ Bitmap[] A03;

    public RV3(RBR rbr, ArrayList arrayList, CountDownLatch countDownLatch, Bitmap[] bitmapArr) {
        this.A00 = rbr;
        this.A03 = bitmapArr;
        this.A01 = arrayList;
        this.A02 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBR rbr;
        Object objA0h;
        try {
            try {
                rbr = this.A00;
                objA0h = AbstractC93744aC.A0h(rbr.A0P, 0);
            } catch (Exception e) {
                this.A01.add(e);
            }
            if (objA0h == null) {
                throw AnonymousClass001.A0P("glSurfaceOutput is null");
            }
            ((R6H) objA0h).Bi2();
            Bitmap[] bitmapArr = this.A03;
            C53734QZx c53734QZx = rbr.A0G;
            bitmapArr[0] = Q8T.A00(c53734QZx.A0C, c53734QZx.A0A);
        } finally {
            this.A02.countDown();
        }
    }
}
