package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.google.common.base.Function;
import java.util.concurrent.Executor;

/* renamed from: X.8Xh */
/* loaded from: classes5.dex */
public final class C177868Xh {
    public final C113595Um A00 = (C113595Um) C272118f.A01(67301);
    public final C0M4 A01 = new C271818c(66531);
    public final Executor A02;

    public C177868Xh() {
        this.A02 = Runtime.getRuntime().availableProcessors() > 1 ? (Executor) C272118f.A01(16407) : (Executor) C272118f.A01(16398);
    }

    public C2AH A00(FbUserSession fbUserSession, String str, float f) {
        C177878Xi c177878Xi = (C177878Xi) this.A01.get();
        return C2AA.A02(new Function() { // from class: X.8Xj
            public final /* synthetic */ float A00;
            public final /* synthetic */ FbUserSession A01;
            public final /* synthetic */ C177868Xh A02;

            public C177888Xj(FbUserSession fbUserSession2, C177868Xh this, float f2) {
                c177868Xh = this;
                fbUserSession = fbUserSession2;
                f = f2;
            }

            @Override // com.google.common.base.Function
            public /* bridge */ /* synthetic */ Object apply(Object obj) {
                int width;
                int height;
                Bitmap bitmap = (Bitmap) obj;
                C177868Xh c177868Xh = c177868Xh;
                float f2 = f;
                C02M.A05("blur", 230897650);
                NativeBlurFilter.iterativeBoxBlur(bitmap, 2, 5);
                C02M.A00(-1961470965);
                C02M.A05("scale_saturate", 593433084);
                Resources system = Resources.getSystem();
                int iMax = Math.max(bitmap.getWidth(), c177868Xh.A00.A07() / 10);
                float f3 = iMax;
                int iMax2 = Math.max(bitmap.getHeight(), Math.round(f3 / f2));
                float fMin = 1.0f;
                if (iMax > bitmap.getWidth() || iMax2 > bitmap.getHeight()) {
                    fMin = Math.min((f3 * 1.0f) / bitmap.getWidth(), (iMax2 * 1.0f) / bitmap.getHeight());
                    width = (int) ((bitmap.getWidth() * fMin) + 0.5f);
                    height = (int) ((bitmap.getHeight() * fMin) + 0.5f);
                } else {
                    width = bitmap.getWidth();
                    height = bitmap.getHeight();
                }
                C02M.A05("createBitmap", 292881205);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                C02M.A00(-2007335836);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.scale(fMin, fMin);
                Paint paint = new Paint(3);
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(1.1f);
                float[] array = colorMatrix.getArray();
                float[] fArr = new float[20];
                int i = 0;
                System.arraycopy(array, 0, fArr, 0, array.length);
                do {
                    fArr[i] = fArr[i] * 1.1f;
                    i++;
                } while (i < 15);
                fArr[4] = fArr[4] + 0.1f;
                fArr[9] = fArr[9] + 0.1f;
                fArr[14] = fArr[14] + 0.1f;
                colorMatrix.set(fArr);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(system, bitmapCreateBitmap);
                C02M.A00(1151758070);
                bitmap.recycle();
                return bitmapDrawable;
            }
        }, c177878Xi.A03.submit(new C8sB(c177878Xi, fbUserSession2, str, 1)), this.A02);
    }
}
