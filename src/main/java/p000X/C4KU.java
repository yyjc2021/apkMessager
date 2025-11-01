package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.4KU, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4KU {
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2D2 A00(Bitmap bitmap, Matrix matrix, C4KU c4ku, int i, int i2, int i3, int i4, boolean z) {
        C2D2 c2d2A04;
        Canvas canvas;
        Paint paint;
        if (bitmap != null) {
            boolean z2 = i >= 0;
            String str = "x must be >= 0";
            if (z2) {
                boolean z3 = i2 >= 0;
                String str2 = "y must be >= 0";
                if (z3) {
                    A02(i3, i4);
                    int i5 = i + i3;
                    z2 = i5 <= bitmap.getWidth();
                    str = "x + width must be <= bitmap.width()";
                    if (z2) {
                        int i6 = i2 + i4;
                        z3 = i6 <= bitmap.getHeight();
                        str2 = "y + height must be <= bitmap.height()";
                        if (z3) {
                            Rect rect = new Rect(i, i2, i5, i6);
                            RectF rectF = new RectF(0.0f, 0.0f, i3, i4);
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap.Config config2 = bitmap.getConfig();
                            if (config2 != null) {
                                int i7 = AbstractC40538JIf.A00[config2.ordinal()];
                                if (i7 == 1) {
                                    config = Bitmap.Config.RGB_565;
                                } else if (i7 == 2) {
                                    config = Bitmap.Config.ALPHA_8;
                                }
                            }
                            if (matrix == null || matrix.isIdentity()) {
                                boolean zHasAlpha = bitmap.hasAlpha();
                                A02(i3, i4);
                                c2d2A04 = c4ku.A04(config, i3, i4);
                                Bitmap bitmap2 = (Bitmap) c2d2A04.A09();
                                bitmap2.setHasAlpha(zHasAlpha);
                                if (config == Bitmap.Config.ARGB_8888 && !zHasAlpha) {
                                    bitmap2.eraseColor(-16777216);
                                }
                                Bitmap bitmap3 = (Bitmap) c2d2A04.A09();
                                bitmap3.setDensity(bitmap.getDensity());
                                bitmap3.setHasAlpha(bitmap.hasAlpha());
                                bitmap3.setPremultiplied(bitmap.isPremultiplied());
                                canvas = new Canvas((Bitmap) c2d2A04.A09());
                                paint = null;
                            } else {
                                boolean zRectStaysRect = matrix.rectStaysRect();
                                RectF rectF2 = new RectF();
                                matrix.mapRect(rectF2, rectF);
                                int iRound = Math.round(rectF2.width());
                                int iRound2 = Math.round(rectF2.height());
                                if (!zRectStaysRect) {
                                    config = Bitmap.Config.ARGB_8888;
                                }
                                if (zRectStaysRect) {
                                    boolean z4 = bitmap.hasAlpha();
                                    A02(iRound, iRound2);
                                    c2d2A04 = c4ku.A04(config, iRound, iRound2);
                                    Bitmap bitmap4 = (Bitmap) c2d2A04.A09();
                                    bitmap4.setHasAlpha(z4);
                                    if (config == Bitmap.Config.ARGB_8888 && !z4) {
                                        bitmap4.eraseColor(-16777216);
                                    }
                                    Bitmap bitmap5 = (Bitmap) c2d2A04.A09();
                                    bitmap5.setDensity(bitmap.getDensity());
                                    bitmap5.setHasAlpha(bitmap.hasAlpha());
                                    bitmap5.setPremultiplied(bitmap.isPremultiplied());
                                    canvas = new Canvas((Bitmap) c2d2A04.A09());
                                    canvas.translate(-rectF2.left, -rectF2.top);
                                    canvas.concat(matrix);
                                    paint = new Paint();
                                    paint.setFilterBitmap(z);
                                    if (!zRectStaysRect) {
                                        paint.setAntiAlias(true);
                                    }
                                }
                            }
                            canvas.drawBitmap(bitmap, rect, rectF, paint);
                            canvas.setBitmap(null);
                            return c2d2A04;
                        }
                    }
                    C0CO.A05(z2, str);
                }
                C0CO.A05(z3, str2);
            } else {
                C0CO.A05(z2, str);
            }
        } else {
            C0CO.A03(bitmap, "Source bitmap cannot be null");
        }
        throw C0RU.createAndThrow();
    }

    public static C2D2 A01(Bitmap bitmap, C4KU c4ku) {
        return A00(bitmap, null, c4ku, 0, 0, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void A02(int i, int i2) {
        boolean z = i > 0;
        if (z) {
            boolean z2 = i2 > 0;
            if (z2) {
                return;
            } else {
                C0CO.A05(z2, "height must be > 0");
            }
        } else {
            C0CO.A05(z, "width must be > 0");
        }
        throw C0RU.createAndThrow();
    }

    public final C2D2 A03(int i, int i2) {
        return A04(Bitmap.Config.ARGB_8888, i, i2);
    }

    public abstract C2D2 A04(Bitmap.Config config, int i, int i2);

    public C2D2 A05(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return A00(bitmap, null, this, i, i2, i3, i4, false);
    }

    public C2D2 A06(Bitmap bitmap, int i, int i2, boolean z) {
        A02(i, i2);
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        matrix.setScale(i / width, i2 / height);
        return A00(bitmap, matrix, this, 0, 0, width, height, z);
    }
}
