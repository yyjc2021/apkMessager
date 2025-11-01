package com.facebook.wearable.common.comms.rtc.hera.video.util;

import android.view.Surface;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.JavaI420Buffer;
import com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame;
import com.meta.wearable.warp.core.intf.common.IManagedBufferPool;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93764aE;
import p000X.C24750yX;
import p000X.C36563HYq;
import p000X.KTK;

/* loaded from: classes8.dex */
public final class SurfaceI420Renderer {
    public IRawVideoSource.Output currentOutput;
    public final RawVideoFrameDistributor frameDistributor;
    public Surface surface;

    public /* synthetic */ SurfaceI420Renderer(EglBase.Context context, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : context);
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final void onFrame(int i, int i2, IManagedBufferPool.IManagedBuffer iManagedBuffer, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, long j) {
        AbstractC93764aE.A0k(2, iManagedBuffer, byteBuffer, byteBuffer2);
        C24750yX.A0G(byteBuffer3, 5);
        VideoFrame videoFrame = new VideoFrame(JavaI420Buffer.wrap(i, i2, byteBuffer, i3, byteBuffer2, i4, byteBuffer3, i5, new KTK(iManagedBuffer)), i6, j);
        this.frameDistributor.A03(videoFrame);
        videoFrame.release();
    }

    public final void release() {
        C36563HYq.A01(this, 9);
    }

    public final void setSurface(Surface surface) {
        if (C24750yX.areEqual(this.surface, surface)) {
            return;
        }
        IRawVideoSource.Output output = this.currentOutput;
        if (output != null) {
            this.frameDistributor.removeOutput(output);
        }
        this.currentOutput = null;
        if (surface != null) {
            IRawVideoSource.SurfaceOutput surfaceOutput = new IRawVideoSource.SurfaceOutput(surface);
            this.frameDistributor.addOutput(surfaceOutput);
            this.currentOutput = surfaceOutput;
        }
        this.surface = surface;
    }

    public final void start() {
        C36563HYq.A01(this, 10);
    }

    public final void stop() {
        C36563HYq.A01(this, 11);
    }

    public SurfaceI420Renderer(EglBase.Context context) {
        this.frameDistributor = new RawVideoFrameDistributor(context, null, false);
    }

    public SurfaceI420Renderer() {
        this(null);
    }
}
