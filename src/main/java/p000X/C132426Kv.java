package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.6Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132426Kv implements InterfaceC56064RvE {
    public final /* synthetic */ HeroPlayerSetting A00;

    public C132426Kv(HeroPlayerSetting heroPlayerSetting) {
        this.A00 = heroPlayerSetting;
    }

    @Override // p000X.InterfaceC56064RvE
    public boolean DEF(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        return "application/x-mp4-vtt".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str);
    }
}
