package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.GlTextureFrameBuffer;

/* loaded from: classes10.dex */
public final class RSG implements Runnable {
    public static final String __redex_internal_original_name = "RenderThread$handleFrameAvailable$buffer$1";
    public final /* synthetic */ GlTextureFrameBuffer A00;
    public final /* synthetic */ HandlerThreadC51365Orl A01;

    public RSG(GlTextureFrameBuffer glTextureFrameBuffer, HandlerThreadC51365Orl handlerThreadC51365Orl) {
        this.A01 = handlerThreadC51365Orl;
        this.A00 = glTextureFrameBuffer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A07.add(this.A00);
    }
}
