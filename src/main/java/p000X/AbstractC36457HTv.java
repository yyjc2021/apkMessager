package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.facebook.common.callercontext.CallerContext;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.HTv */
/* loaded from: classes8.dex */
public abstract class AbstractC36457HTv implements C4ZN {
    public static Method A00;
    public static final Bitmap.Config A01 = Bitmap.Config.ARGB_8888;

    public void A02(Bitmap bitmap) {
        Canvas canvasA0S;
        float f;
        float f2;
        float f3;
        float f4;
        Path pathA0W;
        Paint paint;
        if (this instanceof IEH) {
            K4Y k4y = ((IEH) this).A00;
            SoftReference softReference = new SoftReference(bitmap);
            CallerContext callerContext = K4Y.A0Q;
            k4y.A0I = softReference;
            return;
        }
        if (this instanceof IEI) {
            IEI iei = (IEI) this;
            canvasA0S = AbstractC36435HSq.A0S(bitmap);
            J49 j49A00 = AbstractC40383JCa.A00(bitmap.getWidth(), bitmap.getHeight(), iei.A01, iei.A00, iei.A02);
            float f5 = j49A00.A01;
            float f6 = j49A00.A02;
            float f7 = j49A00.A00;
            pathA0W = AbstractC36435HSq.A0W();
            pathA0W.addCircle(f5, f6, f7, Path.Direction.CW);
            paint = IEI.A03;
        } else {
            if (!(this instanceof IEG)) {
                return;
            }
            IEG ieg = (IEG) this;
            canvasA0S = AbstractC36435HSq.A0S(bitmap);
            float width = bitmap.getWidth();
            float height = bitmap.getHeight();
            boolean zA1T = C18O.A1T((height > width ? 1 : (height == width ? 0 : -1)));
            if (zA1T) {
                f = width / 2.0f;
                f2 = height - width;
            } else {
                f = height / 2.0f;
                f2 = width - height;
            }
            float f8 = f2 / 2.0f;
            float f9 = 2.0f * f;
            float f10 = f9 / ieg.A02;
            float f11 = ieg.A01 * f10;
            float f12 = ieg.A00 * f10;
            boolean z = ieg.A04;
            if (zA1T) {
                if (z) {
                    f4 = f11 - f9;
                } else {
                    f3 = (f11 - f12) - f;
                    f11 += f8;
                    float f13 = (f11 - f12) - f;
                    pathA0W = AbstractC36435HSq.A0W();
                    pathA0W.addCircle(f3, f13, f, Path.Direction.CW);
                    paint = ieg.A03;
                }
            } else if (z) {
                f4 = (f11 - f8) + f9;
            } else {
                f3 = (f11 + f8) - f12;
                float f132 = (f11 - f12) - f;
                pathA0W = AbstractC36435HSq.A0W();
                pathA0W.addCircle(f3, f132, f, Path.Direction.CW);
                paint = ieg.A03;
            }
            f3 = (0.0f - f4) + f + f12;
            if (zA1T) {
                f11 += f8;
            }
            float f1322 = (f11 - f12) - f;
            pathA0W = AbstractC36435HSq.A0W();
            pathA0W.addCircle(f3, f1322, f, Path.Direction.CW);
            paint = ieg.A03;
        }
        canvasA0S.drawPath(pathA0W, paint);
    }

    public void A03(Bitmap bitmap, Bitmap bitmap2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            try {
                Method declaredMethod = A00;
                if (declaredMethod == null) {
                    declaredMethod = Class.forName("com.facebook.imagepipeline.nativecode.Bitmaps").getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
                    A00 = declaredMethod;
                }
                declaredMethod.invoke(null, bitmap, bitmap2);
            } catch (ClassNotFoundException e) {
                throw C18N.A0r("Wrong Native code setup, reflection failed.", e);
            } catch (IllegalAccessException e2) {
                throw C18N.A0r("Wrong Native code setup, reflection failed.", e2);
            } catch (NoSuchMethodException e3) {
                throw C18N.A0r("Wrong Native code setup, reflection failed.", e3);
            } catch (InvocationTargetException e4) {
                throw C18N.A0r("Wrong Native code setup, reflection failed.", e4);
            }
        } else {
            AbstractC36435HSq.A0S(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
        A02(bitmap);
    }

    @Override // p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        return null;
    }

    @Override // p000X.C4ZN
    public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = A01;
        }
        C2D2 c2d2A04 = c4ku.A04(config, width, height);
        try {
            A03(AbstractC22353AkE.A0D(c2d2A04), bitmap);
            C2D2 c2d2A07 = c2d2A04.A07();
            c2d2A04.close();
            return c2d2A07;
        } catch (Throwable th) {
            C2D2.A04(c2d2A04);
            throw th;
        }
    }

    @Override // p000X.C4ZN
    public String getName() {
        return this instanceof IEK ? "MediaResource Overlay Image Orientation" : this instanceof IEI ? "FacepilePhotoPostprocessor" : this instanceof IEG ? "ProfilePhotoClipPostprocessor" : "Unknown postprocessor";
    }
}
