package com.mapbox.mapboxsdk.maps.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36438HSt;
import p000X.C0AH;
import p000X.C0VG;
import p000X.C0VI;

/* loaded from: classes8.dex */
public final class CompassView extends ImageView implements Runnable {
    public static final long TIME_FADE_ANIMATION = 500;
    public static final long TIME_MAP_NORTH_ANIMATION = 150;
    public static final long TIME_WAIT_IDLE = 500;
    public MapboxMap.OnCompassAnimationListener compassAnimationListener;
    public C0VG fadeAnimator;
    public boolean fadeCompassViewFacingNorth;
    public boolean isAnimating;
    public float rotation;

    /* renamed from: com.mapbox.mapboxsdk.maps.widgets.CompassView$1 */
    public class C04841 extends C0VI {
        public C04841() {
        }

        @Override // p000X.C0VI, p000X.C0VH
        public void onAnimationEnd(View view) {
            CompassView.this.setLayerType(0, null);
            CompassView.this.setVisibility(4);
            CompassView.this.resetAnimation();
        }
    }

    public CompassView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rotation = 0.0f;
        this.fadeCompassViewFacingNorth = true;
        this.isAnimating = false;
        initialize(context);
    }

    private void initialize(Context context) {
        setEnabled(false);
        AbstractC22355AkG.A15(this, (int) (AbstractC36438HSt.A05(context) * 48.0f));
    }

    private void notifyCompassAnimationListenerWhenAnimating() {
        if (this.isAnimating) {
            this.compassAnimationListener.onCompassAnimation();
        }
    }

    public void fadeCompassViewFacingNorth(boolean z) {
        this.fadeCompassViewFacingNorth = z;
    }

    public Drawable getCompassImage() {
        return getDrawable();
    }

    public void injectCompassAnimationListener(MapboxMap.OnCompassAnimationListener onCompassAnimationListener) {
        this.compassAnimationListener = onCompassAnimationListener;
    }

    public void isAnimating(boolean z) {
        this.isAnimating = z;
    }

    public boolean isFacingNorth() {
        double dAbs = Math.abs(this.rotation);
        return dAbs >= 359.0d || dAbs <= 1.0d;
    }

    public boolean isFadeCompassViewFacingNorth() {
        return this.fadeCompassViewFacingNorth;
    }

    public boolean isHidden() {
        return this.fadeCompassViewFacingNorth && isFacingNorth();
    }

    public void resetAnimation() {
        C0VG c0vg = this.fadeAnimator;
        if (c0vg != null) {
            c0vg.A01();
        }
        this.fadeAnimator = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isHidden()) {
            this.compassAnimationListener.onCompassAnimationFinished();
            resetAnimation();
            setLayerType(2, null);
            C0VG c0vgA03 = C0AH.A03(this);
            c0vgA03.A03(0.0f);
            c0vgA03.A05(500L);
            this.fadeAnimator = c0vgA03;
            c0vgA03.A08(new C0VI() { // from class: com.mapbox.mapboxsdk.maps.widgets.CompassView.1
                public C04841() {
                }

                @Override // p000X.C0VI, p000X.C0VH
                public void onAnimationEnd(View view) {
                    CompassView.this.setLayerType(0, null);
                    CompassView.this.setVisibility(4);
                    CompassView.this.resetAnimation();
                }
            });
        }
    }

    public void setCompassImage(Drawable drawable) {
        setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        if (!z || isHidden()) {
            resetAnimation();
            setAlpha(0.0f);
            i = 4;
        } else {
            resetAnimation();
            setAlpha(1.0f);
            i = 0;
        }
        setVisibility(i);
    }

    public void update(double d) {
        this.rotation = (float) d;
        if (isEnabled()) {
            if (isHidden()) {
                if (getVisibility() == 4 || this.fadeAnimator != null) {
                    return;
                }
                postDelayed(this, 500L);
                return;
            }
            resetAnimation();
            setAlpha(1.0f);
            setVisibility(0);
            notifyCompassAnimationListenerWhenAnimating();
            setRotation(this.rotation);
        }
    }

    public CompassView(Context context) {
        super(context);
        this.rotation = 0.0f;
        this.fadeCompassViewFacingNorth = true;
        this.isAnimating = false;
        initialize(context);
    }

    public CompassView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rotation = 0.0f;
        this.fadeCompassViewFacingNorth = true;
        this.isAnimating = false;
        initialize(context);
    }
}
