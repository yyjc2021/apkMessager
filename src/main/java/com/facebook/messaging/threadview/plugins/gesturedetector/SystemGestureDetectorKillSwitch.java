package com.facebook.messaging.threadview.plugins.gesturedetector;

import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C1CO;

/* loaded from: classes4.dex */
public final class SystemGestureDetectorKillSwitch {
    public static final boolean A00() {
        return Build.VERSION.SDK_INT >= 29 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313291357756419L);
    }
}
