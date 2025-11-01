package p000X;

import android.media.ImageReader;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public final class RVK implements Runnable {
    public static final String __redex_internal_original_name = "SurfaceWrapper$getInputSurface$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C54093Qob A02;
    public final /* synthetic */ QNC A03;
    public final /* synthetic */ CountDownLatch A04;

    public RVK(C54093Qob c54093Qob, QNC qnc, CountDownLatch countDownLatch, int i, int i2) {
        this.A02 = c54093Qob;
        this.A01 = i;
        this.A00 = i2;
        this.A04 = countDownLatch;
        this.A03 = qnc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C54093Qob c54093Qob = this.A02;
            C54093Qob.A08(c54093Qob);
            ImageReader imageReaderNewInstance = ImageReader.newInstance(this.A01, this.A00, c54093Qob.A00, c54093Qob.A01, c54093Qob.A02);
            C24750yX.A0C(imageReaderNewInstance);
            c54093Qob.A0F = false;
            c54093Qob.A0E = false;
            c54093Qob.A0B = null;
            imageReaderNewInstance.setOnImageAvailableListener(new C54120Qph(c54093Qob, this.A03), c54093Qob.A04);
            c54093Qob.A0A = imageReaderNewInstance;
        } finally {
            this.A04.countDown();
        }
    }
}
