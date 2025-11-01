package p000X;

import android.graphics.Bitmap;
import com.facebook.messaging.camerautil.CropImage;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class KWR implements Runnable {
    public static final String __redex_internal_original_name = "CropImage$3$1";
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ KRN A01;
    public final /* synthetic */ CountDownLatch A02;

    public KWR(Bitmap bitmap, KRN krn, CountDownLatch countDownLatch) {
        this.A01 = krn;
        this.A00 = bitmap;
        this.A02 = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.A00;
        CropImage cropImage = this.A01.A00;
        if (bitmap != cropImage.A06 && bitmap != null) {
            cropImage.A08.setImageBitmap(bitmap);
            cropImage.A06.recycle();
            cropImage.A06 = bitmap;
        }
        this.A02.countDown();
    }
}
