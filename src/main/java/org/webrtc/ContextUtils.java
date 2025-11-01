package org.webrtc;

import android.content.Context;
import p000X.AnonymousClass001;

/* loaded from: classes5.dex */
public class ContextUtils {
    public static final String TAG = "ContextUtils";
    public static Context applicationContext;

    @Deprecated
    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void initialize(Context context) {
        if (context == null) {
            throw AnonymousClass001.A0L("Application context cannot be null for ContextUtils.initialize.");
        }
        applicationContext = context;
    }
}
