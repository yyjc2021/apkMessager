package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.FaceDetector;
import com.facebook.messaging.camerautil.CropImage;

/* renamed from: X.KYk */
/* loaded from: classes8.dex */
public final class RunnableC43114KYk implements Runnable {
    public static final String __redex_internal_original_name = "CropImage$6";
    public int A01;
    public Matrix A02;
    public final /* synthetic */ CropImage A04;
    public float A00 = 1.0f;
    public FaceDetector.Face[] A03 = new FaceDetector.Face[3];

    public RunnableC43114KYk(CropImage cropImage) {
        this.A04 = cropImage;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapCreateBitmap;
        CropImage cropImage = this.A04;
        this.A02 = cropImage.A08.getImageMatrix();
        Bitmap bitmap = cropImage.A06;
        if (bitmap == null) {
            bitmapCreateBitmap = null;
        } else {
            if (bitmap.getWidth() > 256) {
                this.A00 = 256.0f / cropImage.A06.getWidth();
            }
            Matrix matrixA0T = AbstractC36435HSq.A0T();
            float f = this.A00;
            matrixA0T.setScale(f, f);
            Bitmap bitmap2 = cropImage.A06;
            int width = bitmap2.getWidth();
            int height = cropImage.A06.getHeight();
            AbstractC11090Sv.A00(bitmap2);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrixA0T, true);
        }
        this.A00 = 1.0f / this.A00;
        if (bitmapCreateBitmap != null) {
            this.A01 = new FaceDetector(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), 3).findFaces(bitmapCreateBitmap, this.A03);
            if (bitmapCreateBitmap != cropImage.A06) {
                bitmapCreateBitmap.recycle();
            }
        }
        cropImage.A0H.post(new KRO(this));
    }
}
