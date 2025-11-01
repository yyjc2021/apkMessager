package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;

/* renamed from: X.5cu */
/* loaded from: classes4.dex */
public final class C115995cu {
    public boolean A00 = false;
    public final InterfaceC55794Rpn A01;
    public final C116265dO A02;
    public final EnumC115975cr A03;
    public final EnumC115985cs A04;
    public final HeroPlayerSetting A05;

    public C115995cu(InterfaceC55794Rpn interfaceC55794Rpn, C116265dO c116265dO, EnumC115975cr enumC115975cr, EnumC115985cs enumC115985cs, HeroPlayerSetting heroPlayerSetting) {
        this.A02 = c116265dO;
        this.A01 = interfaceC55794Rpn;
        this.A03 = enumC115975cr;
        this.A05 = heroPlayerSetting;
        this.A04 = heroPlayerSetting.gen.correct_sponsored_content_type_attribution ? enumC115985cs : EnumC115985cs.GENERAL;
    }
}
