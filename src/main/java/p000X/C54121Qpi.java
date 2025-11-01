package p000X;

import android.media.Image;
import android.media.ImageReader;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qpi */
/* loaded from: classes10.dex */
public final class C54121Qpi implements ImageReader.OnImageAvailableListener {

    /* renamed from: $t */
    public final int f3133$t;
    public final Object A00;

    public C54121Qpi(Object obj, int i) {
        this.f3133$t = i;
        this.A00 = obj;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) throws IOException {
        switch (this.f3133$t) {
            case 0:
                C52595Pq2 c52595Pq2 = (C52595Pq2) this.A00;
                ImageReader imageReader2 = c52595Pq2.A02;
                if (imageReader2 != null) {
                    imageReader2.setOnImageAvailableListener(null, null);
                }
                QMa qMa = c52595Pq2.A03;
                c52595Pq2.A03 = null;
                try {
                    if (qMa != null) {
                        try {
                            Image imageAcquireNextImage = imageReader.acquireNextImage();
                            if (imageAcquireNextImage != null) {
                                try {
                                    Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                                    if (planes != null && planes.length > 0) {
                                        ByteBuffer buffer = planes[0].getBuffer();
                                        buffer.rewind();
                                        bArrA01 = new byte[buffer.remaining()];
                                        buffer.get(bArrA01);
                                    }
                                    imageAcquireNextImage.close();
                                } catch (Throwable th) {
                                    try {
                                        imageAcquireNextImage.close();
                                    } catch (Throwable th2) {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    }
                                    throw th;
                                }
                            }
                        } catch (Exception e) {
                            Log.e("DefaultPhotoProcessor", AbstractC10760Rg.A1C("Failed to acquire image: ", e), e);
                        }
                        return;
                    }
                    return;
                } finally {
                    bArrA01 = C53841Qh7.A00() ? C53841Qh7.A01() : null;
                    int i = c52595Pq2.A00;
                    C52455Pnf c52455Pnf = new C52455Pnf();
                    c52455Pnf.A01 = bArrA01;
                    c52455Pnf.A00 = i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qMa.A00(c52455Pnf);
                }
            case 1:
                R84 r84 = (R84) this.A00;
                Image image = r84.A00;
                if (image != null) {
                    image.close();
                }
                r84.A00 = imageReader.acquireNextImage();
                R84.A00(r84);
                return;
            default:
                R85 r85 = (R85) this.A00;
                Image image2 = r85.A00;
                if (image2 != null) {
                    image2.close();
                }
                try {
                    r85.A00 = imageReader.acquireNextImage();
                    R85.A01(r85);
                    return;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
