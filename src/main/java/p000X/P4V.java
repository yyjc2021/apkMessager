package p000X;

import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videorender.gen.VideoRenderApi;
import com.facebook.rsys.videorender.gen.VideoRenderProxy;
import org.webrtc.VideoSink;

/* loaded from: classes10.dex */
public abstract class P4V extends VideoRenderProxy {
    public VideoRenderApi A00;

    @Override // com.facebook.rsys.videorender.gen.VideoRenderProxy
    public void renderFrame(RSVideoFrame rSVideoFrame, Object obj, int i) {
        try {
            if (obj instanceof InterfaceC55703Rn4) {
                ((InterfaceC55703Rn4) obj).C6r(rSVideoFrame);
            } else {
                if (!(obj instanceof VideoSink)) {
                    throw AbstractC10760Rg.A04("Invalid type for renderTarget: ", obj != null ? obj.getClass().getTypeName() : null);
                }
                ((VideoSink) obj).onFrame(rSVideoFrame.getVideoFrame());
            }
        } catch (Throwable th) {
            C18960nH.A0J("WebrtcVideoRenderProxy", "Error rendering frame", th);
            throw th;
        }
    }
}
