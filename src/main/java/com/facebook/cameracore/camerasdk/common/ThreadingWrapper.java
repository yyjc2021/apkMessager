package com.facebook.cameracore.camerasdk.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* loaded from: classes5.dex */
public final class ThreadingWrapper {
    public Handler A00;
    public HandlerThread A01;
    public final Handler A02 = new Handler(Looper.getMainLooper());
}
