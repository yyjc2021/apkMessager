package p000X;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.base.init.AsyncCirclesProgressIndicator;
import com.facebook.messenger.app.MessengerApplication;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.0Fg */
/* loaded from: classes.dex */
public final class C08420Fg {
    public Resources.Theme A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Activity A06;
    public final boolean A07;

    public C08420Fg(Activity activity, MessengerApplication messengerApplication) {
        C24750yX.A0G(messengerApplication, 1);
        boolean zA0T = messengerApplication.A0T();
        int i = messengerApplication.A0T() ? C01872._name_removed__res_0x7f1800c4 : C01872._name_removed__res_0x7f18018e;
        int i2 = messengerApplication.A0T() ? C01872._name_removed__res_0x7f180094 : C01872._name_removed__res_0x7f1802a5;
        int i3 = messengerApplication.A0T() ? C01872._name_removed__res_0x7f18000c : C01872._name_removed__res_0x7f180003;
        int i4 = messengerApplication.A0T() ? C01903.messenger_logo_dark_primarydex : C01903.messenger_logo_light_primarydex;
        int i5 = messengerApplication.A0T() ? C01903.messenger_from_meta_logo_dark_primarydex : C01903.messenger_from_meta_logo_light_primarydex;
        this.A06 = activity;
        this.A07 = zA0T;
        this.A03 = i;
        this.A04 = i2;
        this.A05 = i3;
        this.A02 = i4;
        this.A01 = i5;
    }

    public static final void A02(Window window, boolean z) {
        int systemUiVisibility;
        window.clearFlags(201326592);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        decorView.setSystemUiVisibility(1792 | decorView.getSystemUiVisibility());
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        View decorView2 = window.getDecorView();
        if (z) {
            C24750yX.A0C(decorView2);
            systemUiVisibility = (-8209) & decorView2.getSystemUiVisibility();
        } else {
            C24750yX.A0C(decorView2);
            systemUiVisibility = 8208 | decorView2.getSystemUiVisibility();
        }
        decorView2.setSystemUiVisibility(systemUiVisibility);
    }

    public static final FrameLayout A00(C08420Fg c08420Fg, boolean z) throws Resources.NotFoundException {
        Activity activity = c08420Fg.A06;
        AsyncCirclesProgressIndicator asyncCirclesProgressIndicator = null;
        int i = c08420Fg.A02;
        int i2 = c08420Fg.A01;
        int color = activity.getResources().getColor(c08420Fg.A05);
        if (z) {
            asyncCirclesProgressIndicator = new AsyncCirclesProgressIndicator(activity, Math.round(activity.getResources().getDimension(C01882._name_removed__res_0x7f19002a)), Math.round(activity.getResources().getDimension(2132344837)), (int) activity.getResources().getDimension(C01882._name_removed__res_0x7f19000b), activity.getResources().getColor(c08420Fg.A03), activity.getResources().getColor(c08420Fg.A04));
        }
        Resources resources = activity.getResources();
        Drawable drawable = activity.getDrawable(i);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setBackgroundColor(color);
        frameLayout.setFitsSystemWindows(false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(drawable);
        imageView.setId(1);
        imageView.setPadding(0, 0, 0, (int) TypedValue.applyDimension(1, 64.0f, resources.getDisplayMetrics()));
        frameLayout.addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(activity);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i2);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 81);
        imageView2.setImageBitmap(bitmapDecodeResource);
        imageView2.setId(2);
        imageView2.setPadding(0, 0, 0, (int) TypedValue.applyDimension(1, 32.0f, resources.getDisplayMetrics()));
        frameLayout.addView(imageView2, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 17);
        if (drawable != null) {
            int i3 = resources.getConfiguration().orientation;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (i3 == 2) {
                intrinsicHeight /= 3;
            }
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = intrinsicHeight;
        }
        if (asyncCirclesProgressIndicator != null) {
            asyncCirclesProgressIndicator.setId(3);
            frameLayout.addView(asyncCirclesProgressIndicator, layoutParams3);
        }
        frameLayout.setPadding(0, 0, 0, (int) TypedValue.applyDimension(1, 48.0f, resources.getDisplayMetrics()));
        return frameLayout;
    }

    public final void A03() {
        Activity activity = this.A06;
        A01(activity, this, !C16320gt.A01(activity).A3y);
        if (Build.VERSION.SDK_INT < 31) {
            AbstractC08590Gb.A00(activity, A00(this, false), this.A07);
        }
    }

    public static final void A01(Activity activity, C08420Fg c08420Fg, boolean z) {
        Window window = activity.getWindow();
        if (window != null) {
            Window window2 = activity.getWindow();
            C24750yX.A0C(window2);
            if (!window2.hasFeature(1)) {
                try {
                    window2.requestFeature(1);
                } catch (Exception e) {
                    C18960nH.A0R("FbMainActivitySplashHelper", e, "Unable to request FEATURE_NO_TITLE (setContentView already called?)");
                }
            }
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.windowIsFloating, typedValue, true);
        if (typedValue.type == 18 && typedValue.data != 0) {
            c08420Fg.A00 = activity.getTheme();
            activity.setTheme(C01942._name_removed__res_0x7f1f0345);
        }
        activity.setContentView(A00(c08420Fg, z));
        if (window != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                AbstractC08470Fm.A01(window, c08420Fg.A07);
            } else if (i >= 29) {
                AbstractC23910wZ.A00(window, c08420Fg.A07);
            } else {
                A02(window, c08420Fg.A07);
            }
        }
        window.addFlags(128);
    }
}
