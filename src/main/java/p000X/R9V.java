package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* loaded from: classes10.dex */
public final class R9V implements InterfaceC162897jZ {
    public final /* synthetic */ VpsEventCallback A00;
    public final /* synthetic */ C139376fn A01;

    public R9V(VpsEventCallback vpsEventCallback, C139376fn c139376fn) {
        this.A00 = vpsEventCallback;
        this.A01 = c139376fn;
    }

    @Override // p000X.InterfaceC162897jZ
    public final void logWarning(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        VpsEventCallback vpsEventCallback = this.A00;
        if (vpsEventCallback == null || (str2 = this.A01.A0D.A0K) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5R(str2, "MANIFEST", "FALLBACK_TRIGGERED", str));
    }
}
