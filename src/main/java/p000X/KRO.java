package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.FaceDetector;
import com.facebook.messaging.camerautil.CropImage;
import com.facebook.messaging.camerautil.CropImageView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class KRO implements Runnable {
    public static final String __redex_internal_original_name = "CropImage$6$1";
    public final /* synthetic */ RunnableC43114KYk A00;

    public KRO(RunnableC43114KYk runnableC43114KYk) {
        this.A00 = runnableC43114KYk;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        int iMin;
        int i;
        int i2;
        int i3;
        boolean z;
        RunnableC43114KYk runnableC43114KYk = this.A00;
        CropImage cropImage = runnableC43114KYk.A04;
        int i4 = runnableC43114KYk.A01;
        cropImage.A0F = AbstractC165627oS.A1W(i4, 1);
        if (i4 > 0) {
            for (int i5 = 0; i5 < runnableC43114KYk.A01; i5++) {
                FaceDetector.Face face = runnableC43114KYk.A03[i5];
                PointF pointF = new PointF();
                int iEyesDistance = ((int) (face.eyesDistance() * runnableC43114KYk.A00)) * 2;
                face.getMidPoint(pointF);
                float f = pointF.x;
                float f2 = runnableC43114KYk.A00;
                float f3 = f * f2;
                pointF.x = f3;
                float f4 = pointF.y * f2;
                pointF.y = f4;
                int i6 = (int) f3;
                C41783JnT c41783JnT = new C41783JnT(cropImage.A08);
                Rect rect = new Rect(0, 0, cropImage.A06.getWidth(), cropImage.A06.getHeight());
                float f5 = i6;
                float f6 = (int) f4;
                RectF rectF = new RectF(f5, f6, f5, f6);
                float f7 = -iEyesDistance;
                rectF.inset(f7, f7);
                float f8 = rectF.left;
                if (f8 < 0.0f) {
                    float f9 = -f8;
                    rectF.inset(f9, f9);
                }
                float f10 = rectF.top;
                if (f10 < 0.0f) {
                    float f11 = -f10;
                    rectF.inset(f11, f11);
                }
                float f12 = rectF.right;
                float f13 = rect.right;
                if (f12 > f13) {
                    float f14 = f12 - f13;
                    rectF.inset(f14, f14);
                }
                float f15 = rectF.bottom;
                float f16 = rect.bottom;
                if (f15 > f16) {
                    float f17 = f15 - f16;
                    rectF.inset(f17, f17);
                }
                Matrix matrix = runnableC43114KYk.A02;
                if (cropImage.A00 != 0) {
                    z = true;
                    if (cropImage.A01 == 0) {
                        z = false;
                    }
                }
                c41783JnT.A03(matrix, rect, rectF, z);
                CropImageView cropImageView = cropImage.A08;
                cropImageView.A04.add(c41783JnT);
                cropImageView.invalidate();
            }
        } else {
            C41783JnT c41783JnT2 = new C41783JnT(cropImage.A08);
            int width = cropImage.A06.getWidth();
            int height = cropImage.A06.getHeight();
            Rect rect2 = new Rect(0, 0, width, height);
            if (cropImage.A0C) {
                int i7 = cropImage.A00;
                if (i7 == 0 || (i2 = cropImage.A01) == 0) {
                    iMin = width;
                } else if (i7 / i2 > width / height) {
                    i = (i2 * width) / i7;
                    iMin = width;
                } else {
                    iMin = (i7 * height) / i2;
                }
                i = height;
            } else {
                iMin = (Math.min(width, height) * 4) / 5;
                int i8 = cropImage.A00;
                if (i8 == 0 || (i3 = cropImage.A01) == 0) {
                    i = iMin;
                } else if (i8 > i3) {
                    i = (i3 * iMin) / i8;
                } else {
                    int i9 = (i8 * iMin) / i3;
                    i = iMin;
                    iMin = i9;
                }
            }
            RectF rectFA0b = AbstractC36435HSq.A0b((width - iMin) / 2, (height - i) / 2, r1 + iMin, r0 + i);
            Matrix matrix2 = runnableC43114KYk.A02;
            if (cropImage.A00 != 0) {
                boolean z2 = cropImage.A01 != 0;
                c41783JnT2.A03(matrix2, rect2, rectFA0b, z2);
                CropImageView cropImageView2 = cropImage.A08;
                cropImageView2.A04.add(c41783JnT2);
                cropImageView2.invalidate();
            }
        }
        cropImage.A08.invalidate();
        ArrayList arrayList = cropImage.A08.A04;
        if (arrayList.size() == 1) {
            C41783JnT c41783JnT3 = (C41783JnT) arrayList.get(0);
            cropImage.A09 = c41783JnT3;
            c41783JnT3.A0B = true;
        }
        if (runnableC43114KYk.A01 > 1) {
            AbstractC165607oQ.A1D(cropImage, 2132023693, 0);
        }
    }
}
