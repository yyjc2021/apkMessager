package p000X;

import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;
import com.facebook.rsys.videorender.gen.VideoRenderSurface;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.Ool, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51259Ool extends VideoRenderApi {
    public final VideoRenderApi A00;
    public final /* synthetic */ C51258Ook A01;

    public C51259Ool(C51258Ook c51258Ook, VideoRenderApi videoRenderApi) {
        this.A01 = c51258Ook;
        this.A00 = videoRenderApi;
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public VideoRenderSurface createRenderSurface() {
        VideoRenderSurface videoRenderSurfaceCreateRenderSurface = this.A00.createRenderSurface();
        C24750yX.A0C(videoRenderSurfaceCreateRenderSurface);
        return videoRenderSurfaceCreateRenderSurface;
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public void removeRenderTarget(String str, Object obj, StreamInfo streamInfo, VideoRenderFrameCallback videoRenderFrameCallback) {
        AbstractC93764aE.A13(str, obj, streamInfo);
        C24750yX.A0G(videoRenderFrameCallback, 3);
        WarpLog.Companion.m478d("Hera.MessengerVideoRenderProxy", AbstractC10760Rg.A0Z("removeRenderTarget for ", str));
        this.A00.removeRenderTarget(str, obj, streamInfo, videoRenderFrameCallback);
        if (obj instanceof C54501R8j) {
            this.A01.A01.remove(str);
        }
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public void setDisplayResolution(String str, int i, int i2, int i3) {
        C24750yX.A0G(str, 0);
        this.A00.setDisplayResolution(str, i, i2, i3);
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public void setPeerVideoSuppressed(boolean z, String str) {
        C24750yX.A0G(str, 1);
        this.A00.setPeerVideoSuppressed(z, str);
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public void setRenderTarget(String str, Object obj, StreamInfo streamInfo, VideoRenderFrameCallback videoRenderFrameCallback) {
        AbstractC93764aE.A13(str, obj, streamInfo);
        C24750yX.A0G(videoRenderFrameCallback, 3);
        WarpLog.Companion.m478d("Hera.MessengerVideoRenderProxy", AbstractC10760Rg.A0Z("setRenderTarget for ", str));
        this.A00.setRenderTarget(str, obj, streamInfo, videoRenderFrameCallback);
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderApi
    public void setTotalScreenResolution(int i, int i2) {
        this.A00.setTotalScreenResolution(i, i2);
    }
}
