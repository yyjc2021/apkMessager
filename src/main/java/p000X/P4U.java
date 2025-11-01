package p000X;

import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;

/* loaded from: classes10.dex */
public final class P4U extends VideoRenderFrameCallback {
    public final /* synthetic */ HeraMessengerPluginImplementation A00;
    public final /* synthetic */ C51258Ook A01;
    public final /* synthetic */ C54501R8j A02;

    public P4U(HeraMessengerPluginImplementation heraMessengerPluginImplementation, C51258Ook c51258Ook, C54501R8j c54501R8j) {
        this.A01 = c51258Ook;
        this.A02 = c54501R8j;
        this.A00 = heraMessengerPluginImplementation;
    }

    @Override // com.facebook.rsys.videorender.gen.VideoRenderFrameCallback
    public void onFrame(RSVideoFrame rSVideoFrame, int i) {
        C24750yX.A0G(rSVideoFrame, 0);
        this.A01.renderFrame(rSVideoFrame, this.A02, i);
        HeraMessengerPluginImplementation heraMessengerPluginImplementation = this.A00;
        String str = heraMessengerPluginImplementation.A0B;
        if (str != null) {
            boolean z = heraMessengerPluginImplementation.A0U.get() instanceof C39706Itb;
            RsysBridge rsysBridge = heraMessengerPluginImplementation.A00;
            if (rsysBridge != null) {
                rsysBridge.A05(str, z);
            }
        }
    }
}
