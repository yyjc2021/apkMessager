package p000X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.JDl */
/* loaded from: classes8.dex */
public abstract class AbstractC40416JDl {
    public static final Bitmap A00(ImageView imageView) {
        C24750yX.A0G(imageView, 0);
        Drawable drawable = imageView.getDrawable();
        if (!(drawable instanceof C111585Lb)) {
            if (!(drawable instanceof C37127Hiy)) {
                return null;
            }
            AbstractC40272J7r abstractC40272J7r = ((C37127Hiy) drawable).A0L.A05;
            if (abstractC40272J7r instanceof C37951I1v) {
                return ((C37951I1v) abstractC40272J7r).A02;
            }
            return null;
        }
        C2D2 c2d2 = ((C111585Lb) drawable).A02;
        if (!C2D2.A06(c2d2)) {
            return null;
        }
        C4LQ c4lq = c2d2 != null ? (C4LQ) c2d2.A09() : null;
        if (c4lq instanceof C2D5) {
            return ((C2D5) c4lq).A04;
        }
        return null;
    }
}
