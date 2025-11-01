package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* loaded from: classes10.dex */
public final class R9L implements InterfaceC162847jU {

    /* renamed from: $t */
    public final int f3179$t;
    public final Object A00;
    public final Object A01;

    public R9L(Object obj, Object obj2, int i) {
        this.f3179$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC162847jU
    public void logWarning(String str) {
        String str2;
        if (3 - this.f3179$t != 0) {
            String str3 = ((C132016Je) this.A01).A0R.A0K;
            if (str3 != null) {
                ((C6K6) this.A00).A09.ADL(new P5R(str3, "MEDIA_CODEC_RENDERER_UPGRADE", "MEDIA_CODEC_RENDERER_SUPPORT_FORMAT_CHANGE", str));
                return;
            }
            return;
        }
        C24750yX.A0G(str, 0);
        VpsEventCallback vpsEventCallback = (VpsEventCallback) this.A01;
        if (vpsEventCallback == null || (str2 = ((C139376fn) this.A00).A0D.A0K) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5R(str2, "MEDIA_CODEC_RENDERER_UPGRADE", "MEDIA_CODEC_RENDERER_SUPPORT_FORMAT_CHANGE", str));
    }
}
