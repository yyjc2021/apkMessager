package com.facebook.wearable.common.comms.rtc.hera.video.util;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.facebook.jni.HybridClassBase;
import com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink;
import com.facebook.wearable.common.comms.rtc.hera.intf.IVideoSize;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.SurfaceTextureHelper;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.C24750yX;
import p000X.Q90;
import p000X.RD3;

/* loaded from: classes10.dex */
public abstract class SurfaceFrameExtractorVideoSink extends HybridClassBase implements ISurfaceVideoSink {
    public static final Q90 Companion = new Q90();
    public static final String TAG = "WARP.SurfaceFrameEVSink";
    public final EglBase egl;
    public Function3 onSinkParamsChanged;
    public final Surface srcSurface;
    public final SurfaceTexture srcSurfaceTexture;
    public final SurfaceTextureHelper sth;
    public IVideoSize surfaceSize;

    public SurfaceFrameExtractorVideoSink() {
        EglBase eglBaseCreate = EglBase.CC.create();
        this.egl = eglBaseCreate;
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create(TAG, eglBaseCreate.getEglBaseContext());
        C24750yX.A0C(surfaceTextureHelperCreate);
        this.sth = surfaceTextureHelperCreate;
        SurfaceTexture surfaceTexture = surfaceTextureHelperCreate.surfaceTexture;
        C24750yX.A0C(surfaceTexture);
        this.srcSurfaceTexture = surfaceTexture;
        this.srcSurface = new Surface(surfaceTexture);
    }

    private final void onSinkParamsChanged(int i, int i2, int i3) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (i2 > 0 && i3 > 0) {
            this.surfaceSize = new VideoSize(i2, i3);
        }
        Function3 onSinkParamsChanged = getOnSinkParamsChanged();
        if (onSinkParamsChanged != null) {
            onSinkParamsChanged.invoke(numValueOf, this.surfaceSize, null);
        }
    }

    private final void setFrameExtractionEnabled(boolean z) {
        SurfaceTextureHelper surfaceTextureHelper = this.sth;
        if (z) {
            surfaceTextureHelper.startListening(new RD3(this));
        } else {
            surfaceTextureHelper.stopListening();
        }
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void addSurfaceListener(Function1 function1) {
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public Function3 getOnSinkParamsChanged() {
        return this.onSinkParamsChanged;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public IVideoSize getSinkSize() {
        return this.surfaceSize;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public Surface getSurface() {
        return this.srcSurface;
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void notifySourceSizeChanged(int i, int i2) {
        this.sth.setTextureSize(i, i2);
    }

    public abstract void onFrame(VideoFrame videoFrame);

    public void release() {
        this.sth.stopListening();
        this.sth.dispose();
        this.srcSurface.release();
        this.srcSurfaceTexture.release();
        this.egl.release();
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.ISurfaceVideoSink
    public void removeSurfaceListener(Function1 function1) {
    }

    @Override // com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSink
    public void setOnSinkParamsChanged(Function3 function3) {
        this.onSinkParamsChanged = function3;
        if (function3 != null) {
            function3.invoke(null, this.surfaceSize, null);
        }
    }
}
