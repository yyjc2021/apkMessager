package p000X;

import android.util.Log;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import kotlin.jvm.functions.Function3;
import org.webrtc.VideoFrame;

/* renamed from: X.R8j */
/* loaded from: classes10.dex */
public final class C54501R8j implements InterfaceC55703Rn4 {
    public final /* synthetic */ AbstractC51210Oml A00;

    public C54501R8j(AbstractC51210Oml abstractC51210Oml) {
        this.A00 = abstractC51210Oml;
    }

    @Override // p000X.InterfaceC55703Rn4
    public void C6r(RSVideoFrame rSVideoFrame) {
        C24750yX.A0G(rSVideoFrame, 0);
        AbstractC51210Oml abstractC51210Oml = this.A00;
        Function3 function3 = abstractC51210Oml.A00;
        if (function3 != null) {
            try {
                VideoFrame videoFrame = rSVideoFrame.getVideoFrame();
                C24750yX.A0C(videoFrame);
                com.facebook.wearable.common.comms.rtc.hera.video.core.VideoFrame videoFrameA00 = AbstractC53246Q8x.A00((YuvConverter) abstractC51210Oml.A02.getValue(), videoFrame);
                try {
                    try {
                        function3.invoke(videoFrameA00, this, 0);
                    } catch (Exception e) {
                        Log.e("Hera.VideoRenderProxy", AnonymousClass001.A0Z(e, "Error while providing frame to handler: ", AnonymousClass001.A0k()), e);
                    }
                } finally {
                    videoFrameA00.release();
                }
            } catch (Exception e2) {
                Log.e("Hera.VideoRenderProxy", AnonymousClass001.A0Z(e2, "Error while converting video frame to Hera: ", AnonymousClass001.A0k()), e2);
            }
        }
    }
}
