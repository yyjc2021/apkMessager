package com.mapbox.mapboxsdk.maps.renderer;

import android.content.Context;
import com.mapbox.mapboxsdk.LibraryLoader;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.storage.FileSource;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p000X.AbstractC36438HSt;
import p000X.AbstractC50863Ofy;

/* loaded from: classes10.dex */
public abstract class MapRenderer implements MapRendererScheduler {
    public static final String TAG = "Mbgl-MapRenderer";
    public MapboxMap.OnFpsChangedListener onFpsChangedListener;
    public long timeElapsed;
    public long nativePtr = 0;
    public double expectedRenderTime = 0.0d;

    static {
        LibraryLoader.load();
    }

    public MapRenderer(Context context, String str) {
        nativeInitialize(this, AbstractC36438HSt.A05(context), FileSource.getInternalCachePath(context), str);
    }

    private native void nativeInitialize(MapRenderer mapRenderer, float f, String str, String str2);

    private native void nativeOnSurfaceChanged(int i, int i2);

    private native void nativeOnSurfaceCreated();

    private native void nativeOnSurfaceDestroyed();

    private native void nativeRender();

    private void updateFps() {
        long jNanoTime = System.nanoTime();
        this.onFpsChangedListener.onFpsChanged(1.0E9d / (jNanoTime - this.timeElapsed));
        this.timeElapsed = jNanoTime;
    }

    public native void finalize();

    public native void nativeReset();

    public abstract void onDestroy();

    public void onDrawFrame(GL10 gl10) {
        long jNanoTime = System.nanoTime();
        try {
            nativeRender();
        } catch (Error e) {
            Logger.m431e("Mbgl-MapRenderer", e.getMessage());
        }
        double dA0J = AbstractC50863Ofy.A0J(jNanoTime);
        double d = this.expectedRenderTime;
        if (dA0J < d) {
            try {
                Thread.sleep((long) ((d - dA0J) / 1000000.0d));
            } catch (InterruptedException e2) {
                Logger.m431e("Mbgl-MapRenderer", e2.getMessage());
            }
        }
        if (this.onFpsChangedListener != null) {
            updateFps();
        }
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public abstract void onStart();

    public abstract void onStop();

    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        gl10.glViewport(0, 0, i, i2);
        nativeOnSurfaceChanged(i, i2);
    }

    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        nativeOnSurfaceCreated();
    }

    public void onSurfaceDestroyed() {
        nativeOnSurfaceDestroyed();
    }

    public void queueEvent(MapRendererRunnable mapRendererRunnable) {
        queueEvent((Runnable) mapRendererRunnable);
    }

    public void setMaximumFps(int i) {
        if (i > 0) {
            this.expectedRenderTime = 1.0E9d / i;
        }
    }

    public void setOnFpsChangedListener(MapboxMap.OnFpsChangedListener onFpsChangedListener) {
        this.onFpsChangedListener = onFpsChangedListener;
    }
}
