package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.Ihx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39176Ihx extends AbstractC36470HUl {
    @Override // p000X.L6U
    public Integer AYz() {
        return C0RG.A0u;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "PlayerErrorPluginDescriptor";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // p000X.InterfaceC44345Kv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        boolean z;
        C24750yX.A0G(c6j9, 0);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        if (videoPlayerParams == null || videoPlayerParams.A1Z) {
            z = false;
        } else {
            z = true;
            if (videoPlayerParams.A0X != C6J4.RTC_HUDDLE) {
            }
        }
        return !z;
    }
}
