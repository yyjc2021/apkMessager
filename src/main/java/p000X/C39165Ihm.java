package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;

/* renamed from: X.Ihm */
/* loaded from: classes8.dex */
public final class C39165Ihm extends AbstractC36470HUl {
    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0Y;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "BKBloksSubtitlePluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        C24750yX.A0G(c6j9, 0);
        VideoDataSource videoDataSource = c6j9.A03.A0a;
        return (videoDataSource == null || videoDataSource.A05 == null) ? false : true;
    }
}
