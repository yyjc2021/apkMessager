package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.7Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154967Ll extends C51122OkS {
    public VpsEventCallback A00;
    public HeroPlayerSetting A01;
    public Runnable A02;
    public boolean A03;

    private final void A00(String str) {
        VpsEventCallback vpsEventCallback;
        C139376fn c139376fn;
        C131986Jb c131986Jb;
        String str2;
        if (!this.A01.gen.log_prefetch_cancel_event_for_delayed_prefetch_task || !this.A03 || (vpsEventCallback = this.A00) == null || (c139376fn = super.A03) == null || (c131986Jb = c139376fn.A0D) == null || (str2 = c131986Jb.A0K) == null) {
            return;
        }
        vpsEventCallback.ADL(new P5Q(str2, String.valueOf(c139376fn.A0K), str, true));
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void ADu(String str) {
        A00(str);
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void APC() {
        this.A02.run();
    }

    @Override // p000X.C51122OkS, p000X.InterfaceC55991Rts
    public void CPB(String str) {
        A00(str);
    }
}
