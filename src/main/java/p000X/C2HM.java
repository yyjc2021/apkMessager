package p000X;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.2HM */
/* loaded from: classes2.dex */
public final class C2HM {
    public final C2HL A00(Drawable drawable, ImageView.ScaleType scaleType, int i, int i2) {
        Matrix.ScaleToFit scaleToFit;
        float f;
        float f2;
        if (drawable != null) {
            if (scaleType == null) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0 && ImageView.ScaleType.FIT_XY != scaleType && ImageView.ScaleType.MATRIX != scaleType && (i != intrinsicWidth || i2 != intrinsicHeight)) {
                C2HL c2hl = new C2HL();
                boolean z = true;
                if (ImageView.ScaleType.CENTER == scaleType) {
                    c2hl.setTranslate(C27L.A00((i - intrinsicWidth) * 0.5f), C27L.A00((i2 - intrinsicHeight) * 0.5f));
                    if (intrinsicWidth <= i && intrinsicHeight <= i2) {
                        z = false;
                    }
                } else {
                    float f3 = 0.0f;
                    if (ImageView.ScaleType.CENTER_CROP != scaleType) {
                        if (ImageView.ScaleType.CENTER_INSIDE == scaleType) {
                            float fMin = (intrinsicWidth > i || intrinsicHeight > i2) ? Math.min(i / intrinsicWidth, i2 / intrinsicHeight) : 1.0f;
                            float fA00 = C27L.A00((i - (intrinsicWidth * fMin)) * 0.5f);
                            float fA002 = C27L.A00((i2 - (intrinsicHeight * fMin)) * 0.5f);
                            c2hl.setScale(fMin, fMin);
                            c2hl.postTranslate(fA00, fA002);
                            return c2hl;
                        }
                        RectF rectF = new RectF();
                        RectF rectF2 = new RectF();
                        rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
                        rectF2.set(0.0f, 0.0f, i, i2);
                        int i3 = C2HP.A00[scaleType.ordinal()];
                        if (i3 == 1) {
                            scaleToFit = Matrix.ScaleToFit.FILL;
                        } else if (i3 == 2) {
                            scaleToFit = Matrix.ScaleToFit.START;
                        } else if (i3 == 3) {
                            scaleToFit = Matrix.ScaleToFit.CENTER;
                        } else {
                            if (i3 != 4) {
                                throw AnonymousClass001.A0L("Only FIT_... values allowed");
                            }
                            scaleToFit = Matrix.ScaleToFit.END;
                        }
                        c2hl.setRectToRect(rectF, rectF2, scaleToFit);
                        return c2hl;
                    }
                    if (intrinsicWidth * i2 > i * intrinsicHeight) {
                        f = i2 / intrinsicHeight;
                        f3 = (i - (intrinsicWidth * f)) * 0.5f;
                        f2 = 0.0f;
                    } else {
                        f = i / intrinsicWidth;
                        f2 = (i2 - (intrinsicHeight * f)) * 0.5f;
                    }
                    c2hl.setScale(f, f);
                    c2hl.postTranslate(C27L.A00(f3), C27L.A00(f2));
                }
                c2hl.A00 = z;
                return c2hl;
            }
        }
        return null;
    }
}
