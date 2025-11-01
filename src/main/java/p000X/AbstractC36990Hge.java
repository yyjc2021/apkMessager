package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: X.Hge, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36990Hge extends AbstractC37057Hhq {
    public final ValueAnimator.AnimatorUpdateListener animatorListener;
    public int availableHeight;
    public final Context context;
    public int topPadding;

    public AbstractC36990Hge(Context context) {
        C24750yX.A0G(context, 1);
        this.context = context;
        this.animatorListener = C36993Hgh.A00;
    }

    private final Rect getBoundsForAppLogo(int i, int i2) {
        C03R iconSize = getIconSize();
        int iA04 = AbstractC22357AkI.A04(iconSize);
        int iA042 = AbstractC22356AkH.A04(iconSize);
        int i3 = this.topPadding + (this.availableHeight / 2);
        int i4 = i / 2;
        int i5 = iA04 / 2;
        int i6 = iA042 / 2;
        return AbstractC36435HSq.A0Z(i4 - i5, i3 - i6, i4 + i5, i3 + i6);
    }

    private final Rect getBoundsForBrandingDrawable(int i, int i2) {
        int i3 = this.topPadding;
        return AbstractC36435HSq.A0Z(0, i3, i, (i3 * 2) + this.availableHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C03R displayMetrics = getDisplayMetrics();
        int iA04 = AbstractC22357AkI.A04(displayMetrics);
        int iA042 = AbstractC22356AkH.A04(displayMetrics);
        Drawable brandingDrawable = getBrandingDrawable();
        brandingDrawable.setBounds(getBoundsForBrandingDrawable(iA04, iA042));
        Drawable iconDrawable = getIconDrawable();
        if (iconDrawable != null) {
            iconDrawable.setBounds(getBoundsForAppLogo(iA04, iA042));
        }
        new LayerDrawable(this.availableHeight >= AbstractC22356AkH.A04(getIconSize()) ? new Drawable[]{brandingDrawable, iconDrawable} : new Drawable[]{brandingDrawable}).draw(canvas);
    }

    @Override // p000X.AbstractC37057Hhq
    public ValueAnimator.AnimatorUpdateListener getAnimatorListener() {
        return this.animatorListener;
    }

    public abstract Drawable getBrandingDrawable();

    public final C03R getDisplayMetrics() {
        Object systemService;
        String str;
        Integer numValueOf;
        int iHeight;
        int i = Build.VERSION.SDK_INT;
        Context context = this.context;
        if (i >= 30) {
            systemService = context.getSystemService("window");
            str = "null cannot be cast to non-null type android.view.WindowManager";
            if (systemService != null) {
                Rect bounds = ((WindowManager) systemService).getCurrentWindowMetrics().getBounds();
                C24750yX.A0C(bounds);
                numValueOf = Integer.valueOf(bounds.width());
                iHeight = bounds.height();
                return C18O.A0y(numValueOf, iHeight);
            }
            C24750yX.A0K(systemService, str);
            throw C0RU.createAndThrow();
        }
        systemService = context.getSystemService("display");
        str = "null cannot be cast to non-null type android.hardware.display.DisplayManager";
        if (systemService != null) {
            Display display = ((DisplayManager) systemService).getDisplay(0);
            C24750yX.A0C(display);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            display.getRealMetrics(displayMetrics);
            numValueOf = Integer.valueOf(displayMetrics.widthPixels);
            iHeight = displayMetrics.heightPixels;
            return C18O.A0y(numValueOf, iHeight);
        }
        C24750yX.A0K(systemService, str);
        throw C0RU.createAndThrow();
    }

    public abstract Drawable getIconDrawable();

    public C03R getIconSize() {
        return C18O.A0y(Integer.valueOf(((int) AbstractC36438HSt.A05(this.context)) * 60), ((int) AbstractC36438HSt.A05(this.context)) * 60);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // p000X.AbstractC37057Hhq
    public void initializeUnderlay(Context context, InterfaceC44388Kvr interfaceC44388Kvr) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // p000X.AbstractC37057Hhq
    public void setAvailableHeight(int i, int i2) {
        this.availableHeight = i;
        this.topPadding = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
