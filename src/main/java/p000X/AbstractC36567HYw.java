package p000X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.HYw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36567HYw {
    public static final GradientDrawable A00(Resources resources, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(1);
        gradientDrawable.setSize(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190002), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
        return gradientDrawable;
    }

    public static final LayerDrawable A01(Drawable drawable, Drawable drawable2) {
        Drawable drawableA00 = AbstractC125515vV.A00(drawable);
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).setGravity(17);
        } else if (drawableA00 instanceof C2FW) {
            ((AnonymousClass486) drawableA00).A05();
        }
        return new LayerDrawable(new Drawable[]{drawable2, drawable});
    }
}
