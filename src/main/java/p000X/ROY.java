package p000X;

import com.facebook.wearable.common.comms.rtc.hera.video.core.TextureBufferImpl;

/* loaded from: classes10.dex */
public final class ROY implements Runnable {
    public static final String __redex_internal_original_name = "ConversionKt$toWebrtc$1";
    public final /* synthetic */ TextureBufferImpl A00;

    public ROY(TextureBufferImpl textureBufferImpl) {
        this.A00 = textureBufferImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.release();
    }
}
