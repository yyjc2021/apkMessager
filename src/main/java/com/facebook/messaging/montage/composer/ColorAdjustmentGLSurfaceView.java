package com.facebook.messaging.montage.composer;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import p000X.C40652JMu;
import p000X.C42117Jvk;

/* loaded from: classes8.dex */
public class ColorAdjustmentGLSurfaceView extends GLSurfaceView {
    public C42117Jvk A00;
    public C40652JMu A01;

    public ColorAdjustmentGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setEGLContextClientVersion(2);
        C42117Jvk c42117Jvk = new C42117Jvk(getContext());
        this.A00 = c42117Jvk;
        setRenderer(c42117Jvk);
        setRenderMode(0);
    }

    public ColorAdjustmentGLSurfaceView(Context context) {
        super(context);
        setEGLContextClientVersion(2);
        C42117Jvk c42117Jvk = new C42117Jvk(getContext());
        this.A00 = c42117Jvk;
        setRenderer(c42117Jvk);
        setRenderMode(0);
    }
}
