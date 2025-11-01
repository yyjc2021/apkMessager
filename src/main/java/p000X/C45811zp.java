package p000X;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.LevelListDrawable;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1zp */
/* loaded from: classes2.dex */
public final class C45811zp {
    public static final ColorFilter A00(int i) {
        ColorFilter c45881zw;
        C45811zp c45811zp = C45801zo.A03;
        if (i == 0) {
            return null;
        }
        C0AF c0af = C45801zo.A01;
        synchronized (c0af) {
            c45881zw = (ColorFilter) AbstractC07690Bw.A00(c0af, i);
            if (c45881zw == null) {
                c45881zw = new C45881zw(i);
                c0af.A08(i, c45881zw);
            }
        }
        return c45881zw;
    }

    public static final Drawable A01(Resources resources, Drawable drawable, int i) {
        int level = drawable.getLevel();
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            drawable = constantState.newDrawable(resources).mutate();
        }
        drawable.setColorFilter(A00(i));
        if (drawable instanceof LevelListDrawable) {
            drawable.setLevel(level);
        }
        return drawable;
    }

    @NeverInline
    public final Drawable A02(Resources resources, int i, int i2) throws Resources.NotFoundException {
        Drawable drawable = resources.getDrawable(i);
        C24750yX.A0C(drawable);
        return A01(resources, drawable, resources.getColor(i2));
    }

    public final Drawable A03(Resources resources, Drawable drawable, int i) {
        Drawable.ConstantState constantState;
        Drawable drawableA01;
        C24750yX.A0G(resources, 0);
        if (drawable == null) {
            return null;
        }
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339167800524987L) && (constantState = drawable.getConstantState()) != null) {
            int iHashCode = constantState.hashCode();
            AnonymousClass065 anonymousClass065 = C45861zu.A02;
            C45861zu c45861zu = (C45861zu) anonymousClass065.A3k();
            if (c45861zu == null) {
                c45861zu = new C45861zu();
            }
            c45861zu.A01 = iHashCode;
            c45861zu.A00 = i;
            C17340kF c17340kF = C45801zo.A02;
            Drawable.ConstantState constantState2 = (Drawable.ConstantState) c17340kF.A03(c45861zu);
            if (constantState2 == null || i == 0 || constantState2.newDrawable(resources).getColorFilter() == null) {
                drawableA01 = A01(resources, drawable, i);
                C4KD c4kd = C45801zo.A04;
                boolean z = drawableA01 instanceof DrawableContainer;
                Drawable current = drawableA01;
                if (z) {
                    current = drawableA01.getCurrent();
                }
                if (current != null) {
                    Drawable current2 = drawableA01;
                    if (z) {
                        current2 = drawableA01.getCurrent();
                    }
                    if (current2 != null) {
                        c4kd.A62(current, current2);
                        Drawable.ConstantState constantState3 = drawableA01.getConstantState();
                        if (constantState3 != null) {
                            c17340kF.A05(c45861zu, constantState3);
                            return drawableA01;
                        }
                    }
                }
            } else {
                drawableA01 = constantState2.newDrawable(resources);
            }
            anonymousClass065.Cmm(c45861zu);
            return drawableA01;
        }
        Drawable drawableA012 = A01(resources, drawable, i);
        C4KD c4kd2 = C45801zo.A04;
        if (!(drawable instanceof DrawableContainer) || (drawable = drawable.getCurrent()) != null) {
            Drawable current3 = drawableA012;
            if (drawableA012 instanceof DrawableContainer) {
                current3 = drawableA012.getCurrent();
            }
            if (current3 != null) {
                c4kd2.A62(drawable, current3);
                return drawableA012;
            }
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
