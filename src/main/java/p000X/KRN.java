package p000X;

import com.facebook.messaging.camerautil.CropImage;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public final class KRN implements Runnable {
    public static final String __redex_internal_original_name = "CropImage$3";
    public final /* synthetic */ CropImage A00;

    public KRN(CropImage cropImage) {
        this.A00 = cropImage;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CropImage cropImage = this.A00;
        InterfaceC44572Kys interfaceC44572Kys = cropImage.A0A;
        cropImage.A0H.post(new KWR(interfaceC44572Kys != null ? interfaceC44572Kys.AVf() : cropImage.A06, this, countDownLatch));
        try {
            countDownLatch.await();
            cropImage.A0B.run();
        } catch (InterruptedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
