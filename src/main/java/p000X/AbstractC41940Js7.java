package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Js7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41940Js7 {
    public static final Handler A00 = new HandlerC37153HjX(Looper.getMainLooper());

    public static GradientDrawable A00(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof GradientDrawable) {
            return (GradientDrawable) drawable;
        }
        if (drawable instanceof ScaleDrawable) {
            return A00(((DrawableWrapper) drawable).getDrawable());
        }
        if (!(drawable instanceof StateListDrawable) || drawable.getConstantState() == null) {
            return null;
        }
        DrawableContainer.DrawableContainerState drawableContainerState = (DrawableContainer.DrawableContainerState) drawable.getConstantState();
        for (int i = 0; i < drawableContainerState.getChildCount(); i++) {
            GradientDrawable gradientDrawableA00 = A00(drawableContainerState.getChild(i));
            if (gradientDrawableA00 != null) {
                return gradientDrawableA00;
            }
        }
        return null;
    }

    @NeverInline
    public static C40240J6d A01(HTZ htz) {
        float fAp7 = htz.Ap7(49, 0.0f);
        C40240J6d c40240J6d = new C40240J6d();
        c40240J6d.A0G = false;
        c40240J6d.A0D = null;
        c40240J6d.A00 = (int) (fAp7 * 2.1474836E9f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40240J6d;
    }

    public static void A02(C40240J6d c40240J6d, int i) {
        GradientDrawable gradientDrawable = c40240J6d.A0A;
        if (gradientDrawable == null || c40240J6d.A0B == null || c40240J6d.A0C == null) {
            return;
        }
        gradientDrawable.setSize(-1, i);
        c40240J6d.A0B.setSize(-1, i);
        c40240J6d.A0C.setSize(-1, i);
    }
}
