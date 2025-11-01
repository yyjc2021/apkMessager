package com.facebook.traffic.tasossignalsinterface;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import p000X.C24750yX;
import p000X.InterfaceC162137iF;
import p000X.InterfaceC162147iG;

/* loaded from: classes4.dex */
public final class TasosSignalsInterfaceImplFactory implements InterfaceC162147iG {
    public static final TasosSignalsInterfaceImplFactory INSTANCE = new TasosSignalsInterfaceImplFactory();

    @Override // p000X.InterfaceC162147iG
    public InterfaceC162137iF create(HeroPlayerSetting heroPlayerSetting) {
        C24750yX.A0G(heroPlayerSetting, 0);
        return new TasosSignalsInterfaceImpl(heroPlayerSetting);
    }
}
