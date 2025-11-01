package com.facebook.traffic.tasossignalsinterface;

import com.facebook.traffic.nts.TasosInterface;
import com.facebook.traffic.nts.tasos.congestionmanager.CongestionManager;
import com.facebook.traffic.nts.tasos.congestionmanager.CongestionState;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import p000X.C24750yX;
import p000X.InterfaceC162137iF;

/* loaded from: classes10.dex */
public final class TasosSignalsInterfaceImpl implements InterfaceC162137iF {
    public final HeroPlayerSetting heroPlayerSetting;

    public TasosSignalsInterfaceImpl(HeroPlayerSetting heroPlayerSetting) {
        C24750yX.A0G(heroPlayerSetting, 1);
        this.heroPlayerSetting = heroPlayerSetting;
    }

    public int getCongestionSignal() {
        TasosInterface tasosInterface;
        CongestionManager congestionManager;
        if (!this.heroPlayerSetting.enableTasosCongestionSignal || (tasosInterface = TasosInterface.Companion._instance) == null || (congestionManager = tasosInterface.getCongestionManager()) == null) {
            return -1;
        }
        return congestionManager.getCongestionState();
    }

    @Override // p000X.InterfaceC162137iF
    public boolean isNetworkCongested() {
        return getCongestionSignal() == CongestionState.CONGESTED.getValue();
    }
}
