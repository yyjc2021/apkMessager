package com.facebook.messenger.splashscreen;

import android.os.Bundle;
import android.view.Window;
import com.facebook.base.app.SplashScreenActivity;
import com.facebook.orca.R$drawable.C01903;
import p000X.C0DX;
import p000X.C24440xm;

/* loaded from: classes.dex */
public class MessengerSplashScreenActivity extends SplashScreenActivity {
    @Override // com.facebook.base.app.SplashScreenActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(-1948617271);
        super.onCreate(bundle);
        if (isFinishing()) {
            i = 928768493;
        } else {
            C24440xm c24440xm = new C24440xm(this);
            int i2 = getResources().getConfiguration().uiMode & 48;
            int i3 = C01903.splash_screen;
            if (i2 == 32) {
                i3 = C01903.splash_screen_dark;
            }
            c24440xm.setBackground(getDrawable(i3));
            setContentView(c24440xm);
            int i4 = (getResources().getConfiguration().uiMode & 48) == 32 ? -16777216 : -1;
            Window window = getWindow();
            if (window != null) {
                window.setStatusBarColor(i4);
                window.setNavigationBarColor(i4);
                window.getDecorView().setSystemUiVisibility((getResources().getConfiguration().uiMode & 48) == 32 ? 1280 : 1296);
            }
            i = -80908058;
        }
        C0DX.A07(i, iA00);
    }
}
