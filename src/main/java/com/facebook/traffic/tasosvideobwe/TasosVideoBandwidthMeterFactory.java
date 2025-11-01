package com.facebook.traffic.tasosvideobwe;

import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C115365bj;
import p000X.C116035cz;
import p000X.InterfaceC161577hL;
import p000X.InterfaceC162127iE;
import p000X.InterfaceC165427nw;
import p000X.InterfaceC56114RwE;

/* loaded from: classes4.dex */
public final class TasosVideoBandwidthMeterFactory implements InterfaceC162127iE {
    public static final TasosVideoBandwidthMeterFactory INSTANCE = new TasosVideoBandwidthMeterFactory();

    @Override // p000X.InterfaceC162127iE
    public InterfaceC56114RwE create(InterfaceC161577hL interfaceC161577hL, AbrContextAwareConfiguration abrContextAwareConfiguration, HeroPlayerSetting heroPlayerSetting) {
        InterfaceC165427nw interfaceC165427nw;
        InterfaceC56114RwE c116035cz;
        AbstractC93764aE.A13(interfaceC161577hL, abrContextAwareConfiguration, heroPlayerSetting);
        if (!(interfaceC161577hL instanceof InterfaceC165427nw) || (interfaceC165427nw = (InterfaceC165427nw) interfaceC161577hL) == null) {
            throw AnonymousClass001.A0P("networkStackVideoServiceHelper is not an instance of TigonVideoServiceHelper");
        }
        C115365bj c115365bj = heroPlayerSetting.bandwidthEstimationSetting;
        if (c115365bj.enableFactoryReturnsAlternateBandwidthmeter) {
            c116035cz = new AlternateVideoBandwidthMeter(interfaceC165427nw, abrContextAwareConfiguration);
        } else {
            if (!c115365bj.enableFactoryReturnsClientTransfermonitor) {
                return new TasosVideoBandwidthMeter(interfaceC165427nw, abrContextAwareConfiguration, c115365bj);
            }
            c116035cz = new C116035cz(interfaceC165427nw, abrContextAwareConfiguration);
        }
        return c116035cz;
    }
}
