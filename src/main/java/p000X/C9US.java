package p000X;

import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videorender.gen.VideoRenderFrameCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import org.webrtc.VideoFrame;
import redex.C$StoreFenceHelper;

/* renamed from: X.9US */
/* loaded from: classes5.dex */
public final class C9US extends VideoRenderFrameCallback {
    public C0Js A00;
    public BTN A01;
    public WeakReference A02;
    public boolean A03;

    @Override // com.facebook.rsys.videorender.gen.VideoRenderFrameCallback
    public void onFrame(RSVideoFrame rSVideoFrame, int i) {
        VideoFrame videoFrame;
        C03R c03r;
        C24750yX.A0G(rSVideoFrame, 0);
        SurfaceViewVideoViewController surfaceViewVideoViewController = (SurfaceViewVideoViewController) this.A02.get();
        if (surfaceViewVideoViewController != null) {
            surfaceViewVideoViewController.A0B = this.A00.now();
            int rotatedWidth = rSVideoFrame.getVideoFrame().getRotatedWidth();
            int rotatedHeight = rSVideoFrame.getVideoFrame().getRotatedHeight();
            C03R c03r2 = surfaceViewVideoViewController.A0C;
            if (c03r2 == null || rotatedWidth != AnonymousClass001.A01(c03r2.first) || (c03r = surfaceViewVideoViewController.A0C) == null || rotatedHeight != AnonymousClass001.A01(c03r.second)) {
                surfaceViewVideoViewController.A0C = C18O.A0y(Integer.valueOf(rotatedWidth), rotatedHeight);
                surfaceViewVideoViewController.A02().post(new AUA(surfaceViewVideoViewController, rotatedWidth, rotatedHeight));
            }
            final Function0 function0 = surfaceViewVideoViewController.A0D;
            if (function0 != null) {
                surfaceViewVideoViewController.A0D = null;
                surfaceViewVideoViewController.A02().post(new Runnable() { // from class: X.AQg
                    public static final String __redex_internal_original_name = "SurfaceViewVideoViewControllerKt$sam$java_lang_Runnable$0";

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        function0.invoke();
                    }
                });
            }
            if (!this.A03 && this.A01.A01) {
                rSVideoFrame.registerFrameRenderedCallback();
                this.A03 = true;
            }
            if (this.A01.A01) {
                rSVideoFrame.onFrameReadyToRender();
                VideoFrame videoFrame2 = rSVideoFrame.getVideoFrame();
                C24750yX.A0C(videoFrame2);
                C21858AbX c21858AbX = new C21858AbX(videoFrame2.buffer, videoFrame2.rotation, videoFrame2.timestampNs);
                c21858AbX.A00 = rSVideoFrame;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                videoFrame = c21858AbX;
            } else {
                videoFrame = rSVideoFrame.getVideoFrame();
            }
            C24750yX.A0F(videoFrame);
            surfaceViewVideoViewController.A02().onFrame(videoFrame);
        }
    }
}
