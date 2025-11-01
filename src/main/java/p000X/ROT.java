package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.EglBase;
import com.facebook.wearable.common.comms.rtc.hera.video.core.GlTextureFrameBuffer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class ROT implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$quitAndJoin$1";
    public final /* synthetic */ HandlerThreadC51365Orl A00;

    public ROT(HandlerThreadC51365Orl handlerThreadC51365Orl) {
        this.A00 = handlerThreadC51365Orl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HandlerThreadC51365Orl handlerThreadC51365Orl = this.A00;
        RawVideoFrameDistributor rawVideoFrameDistributor = handlerThreadC51365Orl.A03;
        synchronized (rawVideoFrameDistributor.A04) {
            rawVideoFrameDistributor.A01 = null;
        }
        EglBase eglBase = handlerThreadC51365Orl.A01;
        eglBase.makeCurrent();
        Iterator it = handlerThreadC51365Orl.A05.iterator();
        while (it.hasNext()) {
            ((GlTextureFrameBuffer) it.next()).release();
        }
        C52654Pr2 c52654Pr2 = handlerThreadC51365Orl.A02;
        c52654Pr2.A01.release();
        c52654Pr2.A03.release();
        eglBase.release();
    }
}
