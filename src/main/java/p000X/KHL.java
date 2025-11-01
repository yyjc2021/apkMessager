package p000X;

import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes8.dex */
public final class KHL implements U8Q {
    public final /* synthetic */ BKBloksSubtitlePlugin A00;

    public KHL(BKBloksSubtitlePlugin bKBloksSubtitlePlugin) {
        this.A00 = bKBloksSubtitlePlugin;
    }

    @Override // p000X.U8Q
    public float Ahn() {
        BKBloksSubtitlePlugin bKBloksSubtitlePlugin = this.A00;
        VideoPlayerParams videoPlayerParams = bKBloksSubtitlePlugin.A00;
        C206409qg c206409qg = (C206409qg) bKBloksSubtitlePlugin.A0B.get();
        if (videoPlayerParams == null || c206409qg == null) {
            return 1.0f;
        }
        String str = videoPlayerParams.A0u;
        C24750yX.A0G(str, 0);
        Number number = (Number) c206409qg.A00.A03(str);
        if (number != null) {
            return number.floatValue();
        }
        return 1.0f;
    }
}
