package com.facebook.webrtc;

import com.facebook.jni.HybridClassBase;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.facebook.webrtc.videoframeencodinginfo.LegacyVideoFrameEncodingInfo;
import java.util.concurrent.Callable;
import org.webrtc.legacy.SurfaceTextureHelper;
import org.webrtc.legacy.videoengine.ARGBBuffer;
import org.webrtc.legacy.videoengine.I420Buffer;
import org.webrtc.legacy.videoengine.NV21Buffer;
import org.webrtc.legacy.videoengine.YUV420888Buffer;
import p000X.InterfaceC22235AiE;

/* loaded from: classes5.dex */
public final class MediaCaptureSink extends HybridClassBase implements InterfaceC22235AiE {
    @Override // p000X.InterfaceC22235AiE
    public /* synthetic */ void D0J(Callable callable) {
    }

    @Override // p000X.InterfaceC22235AiE
    public native SurfaceTextureHelper getSurfaceTextureHelper();

    @Override // p000X.InterfaceC22235AiE
    public native boolean hasSharedGlContext();

    @Override // p000X.InterfaceC22235AiE
    public native void onCapturedFrameARGB(ARGBBuffer aRGBBuffer, int i, int i2);

    public native void onCapturedFrameI420(I420Buffer i420Buffer);

    @Override // p000X.InterfaceC22235AiE
    public native void onCapturedFrameNV21(NV21Buffer nV21Buffer);

    @Override // p000X.InterfaceC22235AiE
    public native void onCapturedFrameTex(int i, int i2, float[] fArr, int i3, long j, boolean z);

    @Override // p000X.InterfaceC22235AiE
    public native void onCapturedFrameYUV(YUV420888Buffer yUV420888Buffer);

    @Override // p000X.InterfaceC22235AiE
    public native void setCamera(RtcCameraViewCoordinator rtcCameraViewCoordinator);

    public native void setLegacyVideoFrameEncodingInfo(LegacyVideoFrameEncodingInfo legacyVideoFrameEncodingInfo);
}
