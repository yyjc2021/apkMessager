package p000X;

import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* loaded from: classes8.dex */
public final class KHK implements U8P {
    public final /* synthetic */ BKBloksSubtitlePlugin A00;

    public KHK(BKBloksSubtitlePlugin bKBloksSubtitlePlugin) {
        this.A00 = bKBloksSubtitlePlugin;
    }

    @Override // p000X.U8P
    public int Ahk() {
        BKBloksSubtitlePlugin bKBloksSubtitlePlugin = this.A00;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) bKBloksSubtitlePlugin).A09;
        if (anonymousClass899 == null) {
            L6Q l6q = ((AbstractC36482HUz) bKBloksSubtitlePlugin).A08;
            if (l6q != null) {
                return l6q.Ahp();
            }
            return 0;
        }
        VideoPlayerParams videoPlayerParams = bKBloksSubtitlePlugin.A00;
        if (videoPlayerParams == null) {
            return 0;
        }
        String str = videoPlayerParams.A0u;
        PlayerOrigin playerOrigin = ((AbstractC36482HUz) bKBloksSubtitlePlugin).A03;
        if (playerOrigin != null) {
            return anonymousClass899.A00(playerOrigin, str);
        }
        throw AnonymousClass001.A0O();
    }
}
