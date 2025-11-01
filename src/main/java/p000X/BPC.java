package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes6.dex */
public final class BPC extends AbstractC36457HTv {
    public static final int[] A03 = {Color.argb(MapboxConstants.ANIMATION_DURATION_SHORT, 0, 0, 0), Color.argb(200, 0, 0, 0), Color.argb(255, 0, 0, 0)};
    public final float A00 = 25.0f;
    public final Paint A01 = new Paint(1);
    public final L7M A02 = new L7M(AbstractC10760Rg.A0U("blur_gradient_blur=", 25.0f));

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4 A[Catch: Exception -> 0x0125, all -> 0x0169, TryCatch #0 {all -> 0x0169, blocks: (B:3:0x000d, B:5:0x0025, B:6:0x0028, B:8:0x002e, B:14:0x0062, B:17:0x0068, B:19:0x0087, B:21:0x008c, B:23:0x00ab, B:22:0x00a4, B:24:0x00ae, B:25:0x00b1, B:31:0x00c9, B:34:0x00cf, B:36:0x00ed, B:38:0x00f2, B:40:0x0111, B:39:0x010a, B:41:0x0114, B:42:0x0117, B:43:0x0125), top: B:52:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010a A[Catch: Exception -> 0x0125, all -> 0x0169, TryCatch #0 {all -> 0x0169, blocks: (B:3:0x000d, B:5:0x0025, B:6:0x0028, B:8:0x002e, B:14:0x0062, B:17:0x0068, B:19:0x0087, B:21:0x008c, B:23:0x00ab, B:22:0x00a4, B:24:0x00ae, B:25:0x00b1, B:31:0x00c9, B:34:0x00cf, B:36:0x00ed, B:38:0x00f2, B:40:0x0111, B:39:0x010a, B:41:0x0114, B:42:0x0117, B:43:0x0125), top: B:52:0x000d }] */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        ?? A0Q = C24750yX.A0Q(0, bitmap, c4ku);
        C2D2 c2d2A01 = C4KU.A01(bitmap, c4ku);
        try {
            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A01);
            int width = bitmapA0C.getWidth();
            int height = bitmapA0C.getHeight();
            float f = this.A00;
            if (f > 0.0f) {
                try {
                    int iMin = Math.min((int) f, 25);
                    if (iMin > A0Q) {
                        int width2 = bitmapA0C.getWidth();
                        int height2 = bitmapA0C.getHeight();
                        int i = width2 * height2;
                        int[] iArr = new int[i];
                        bitmapA0C.getPixels(iArr, 0, width2, 0, 0, width2, height2);
                        int[] iArr2 = new int[i];
                        for (int i2 = 0; i2 < height2; i2++) {
                            for (int i3 = 0; i3 < width2; i3++) {
                                int i4 = -iMin;
                                int i5 = 0;
                                int i6 = 0;
                                int i7 = 0;
                                int i8 = 0;
                                int i9 = 0;
                                if (i4 <= iMin) {
                                    while (true) {
                                        int i10 = i3 + i4;
                                        if (i10 >= 0 && i10 < width2) {
                                            int i11 = iArr[(i2 * width2) + i10];
                                            i5 += (i11 >> 24) & 255;
                                            i6 += (i11 >> 16) & 255;
                                            i7 += (i11 >> 8) & 255;
                                            i8 += i11 & 255;
                                            i9++;
                                        }
                                        if (i4 == iMin) {
                                            break;
                                        }
                                        i4++;
                                    }
                                    if (i9 > 0) {
                                        iArr2[(i2 * width2) + i3] = ((i5 / i9) << 24) | ((i6 / i9) << 16) | ((i7 / i9) << 8) | (i8 / i9);
                                    } else {
                                        int i12 = (i2 * width2) + i3;
                                        iArr2[i12] = iArr[i12];
                                    }
                                }
                            }
                        }
                        System.arraycopy(iArr2, 0, iArr, 0, i);
                        int[] iArr3 = new int[i];
                        for (int i13 = 0; i13 < width2; i13++) {
                            for (int i14 = 0; i14 < height2; i14++) {
                                int i15 = -iMin;
                                int i16 = 0;
                                int i17 = 0;
                                int i18 = 0;
                                int i19 = 0;
                                int i20 = 0;
                                if (i15 <= iMin) {
                                    while (true) {
                                        int i21 = i14 + i15;
                                        if (i21 >= 0 && i21 < height2) {
                                            int i22 = iArr[(i21 * width2) + i13];
                                            i16 += (i22 >> 24) & 255;
                                            i17 += (i22 >> 16) & 255;
                                            i18 += (i22 >> 8) & 255;
                                            i19 += i22 & 255;
                                            i20++;
                                        }
                                        if (i15 == iMin) {
                                            break;
                                        }
                                        i15++;
                                    }
                                    if (i20 > 0) {
                                        iArr3[(i14 * width2) + i13] = ((i16 / i20) << 24) | ((i17 / i20) << 16) | ((i18 / i20) << 8) | (i19 / i20);
                                    } else {
                                        int i23 = (i14 * width2) + i13;
                                        iArr3[i23] = iArr[i23];
                                    }
                                }
                            }
                        }
                        System.arraycopy(iArr3, 0, iArr, 0, i);
                        bitmapA0C.setPixels(iArr, 0, width2, 0, 0, width2, height2);
                    }
                } catch (Exception unused) {
                }
            }
            float f2 = height;
            int[] iArr4 = A03;
            float[] fArr = new float[3];
            fArr[0] = 0.0f;
            fArr[A0Q == true ? 1 : 0] = 0.5f;
            fArr[2] = 1.0f;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f2, iArr4, fArr, Shader.TileMode.CLAMP);
            Paint paint = this.A01;
            paint.setShader(linearGradient);
            new Canvas(bitmapA0C).drawRect(0.0f, 0.0f, width, f2, paint);
            C2D2 c2d2A08 = c2d2A01.A08();
            if (c2d2A08 == null) {
                c2d2A08 = c2d2A01;
            }
            c2d2A01.close();
            return c2d2A08;
        } catch (Throwable th) {
            C2D2.A04(c2d2A01);
            throw th;
        }
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public String getName() {
        return "BlurAndGradientPostProcessor";
    }
}
