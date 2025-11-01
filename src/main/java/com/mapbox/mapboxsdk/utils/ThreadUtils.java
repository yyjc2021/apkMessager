package com.mapbox.mapboxsdk.utils;

import android.content.Context;
import android.os.Looper;
import com.mapbox.mapboxsdk.exceptions.CalledFromWorkerThreadException;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class ThreadUtils {
    public static Boolean debug;

    public static void checkThread(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new CalledFromWorkerThreadException(String.format("%s interactions should happen on the UI thread.", str));
        }
    }

    public static ThreadUtils init(Context context) {
        debug = Boolean.valueOf(AnonymousClass001.A1N(context.getApplicationInfo().flags & 2));
        return null;
    }
}
