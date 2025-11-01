package p000X;

import android.graphics.Matrix;
import android.graphics.Rect;

/* renamed from: X.79h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1520079h implements InterfaceC84623wX {
    public static void A00(Matrix matrix, float f, float f2) {
        matrix.postTranslate((int) (f + 0.5f), (int) (f2 + 0.5f));
    }

    public void A01(Matrix matrix, Rect rect, float f, float f2, float f3, float f4, int i, int i2) {
        float fMax;
        float fMax2;
        float fHeight;
        if (this instanceof C53M) {
            float fMin = Math.min(f3, f4);
            matrix.setScale(fMin, fMin);
            A00(matrix, rect.left + ((rect.width() - (i * fMin)) * 0.5f), rect.top + ((rect.height() - (i2 * fMin)) * 0.5f));
            return;
        }
        if (this instanceof C53Q) {
            float fWidth = rect.left;
            if (f4 > f3) {
                fWidth += (rect.width() - (i * f4)) * 0.5f;
                fHeight = rect.top;
                f3 = f4;
            } else {
                fHeight = ((rect.height() - (i2 * f3)) * 0.5f) + rect.top;
            }
            matrix.setScale(f3, f3);
            A00(matrix, fWidth, fHeight);
            return;
        }
        if (this instanceof C53P) {
            float fMin2 = Math.min(Math.min(f3, f4), 1.0f);
            matrix.setScale(fMin2, fMin2);
            A00(matrix, rect.left + ((rect.width() - (i * fMin2)) * 0.5f), rect.top + ((rect.height() - (i2 * fMin2)) * 0.5f));
            return;
        }
        if (this instanceof C53R) {
            if (f4 > f3) {
                float f5 = i * f4;
                fMax = rect.left + Math.max(Math.min((rect.width() * 0.5f) - (f5 * f), 0.0f), rect.width() - f5);
                fMax2 = rect.top;
                f3 = f4;
            } else {
                fMax = rect.left;
                float f6 = i2 * f3;
                fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f6 * f2), 0.0f), rect.height() - f6) + rect.top;
            }
            matrix.setScale(f3, f3);
            A00(matrix, fMax, fMax2);
            return;
        }
        if (this instanceof C7EA) {
            float f7 = rect.left;
            float f8 = rect.top;
            matrix.setScale(f3, f3);
            A00(matrix, f7, f8);
            return;
        }
        if (this instanceof C53K) {
            float f9 = rect.top;
            matrix.setScale(f4, f4);
            A00(matrix, rect.left + ((rect.width() - (i * f4)) * 0.5f), f9);
            return;
        }
        if (this instanceof C53I) {
            float f10 = rect.left;
            float f11 = rect.top;
            matrix.setScale(f3, f4);
            A00(matrix, f10, f11);
            return;
        }
        if (this instanceof C53J) {
            matrix.setScale(f3, f3);
            A00(matrix, rect.left, rect.top + ((rect.height() - (i2 * f3)) * 0.5f));
            return;
        }
        if (this instanceof C53L) {
            float fMin3 = Math.min(f3, f4);
            float f12 = rect.left;
            float f13 = rect.top;
            matrix.setScale(fMin3, fMin3);
            A00(matrix, f12, f13);
            return;
        }
        if (this instanceof C53N) {
            float fMin4 = Math.min(f3, f4);
            matrix.setScale(fMin4, fMin4);
            A00(matrix, rect.left + (rect.width() - (i * fMin4)), rect.top + (rect.height() - (i2 * fMin4)));
            return;
        }
        if (!(this instanceof C53S)) {
            matrix.setTranslate((int) (rect.left + ((rect.width() - i) * 0.5f) + 0.5f), (int) (rect.top + ((rect.height() - i2) * 0.5f) + 0.5f));
        } else {
            float fMin5 = Math.min(f3, f4);
            matrix.setScale(fMin5, fMin5);
            A00(matrix, rect.left, rect.top + (rect.height() - (i2 * fMin5)));
        }
    }

    @Override // p000X.InterfaceC84623wX
    public void BKr(Matrix matrix, Rect rect, float f, float f2, int i, int i2) {
        A01(matrix, rect, f, f2, rect.width() / i, rect.height() / i2, i, i2);
    }
}
