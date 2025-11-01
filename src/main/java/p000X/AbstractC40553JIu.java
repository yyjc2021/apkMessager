package p000X;

import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;

/* renamed from: X.JIu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40553JIu {
    public static boolean A00 = true;

    public static final void A00(Matrix matrix, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 29) {
            imageView.animateTransform(matrix);
            return;
        }
        if (matrix == null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                drawable.setBounds(0, 0, AbstractC36438HSt.A0J(imageView, imageView.getWidth()), AbstractC36439HSu.A05(imageView));
                imageView.invalidate();
                return;
            }
            return;
        }
        if (A00) {
            try {
                imageView.animateTransform(matrix);
            } catch (NoSuchMethodError unused) {
                A00 = false;
            }
        }
    }
}
