package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.6Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132876Mo {
    public final C132016Je A00;
    public final HeroPlayerSetting A01;
    public final Map A02;

    public C132876Mo(C132016Je c132016Je, HeroPlayerSetting heroPlayerSetting) {
        HashMap map = new HashMap();
        this.A02 = map;
        this.A01 = heroPlayerSetting;
        this.A00 = c132016Je;
        map.put(EnumC132886Mp.VOD, new C132896Mq(heroPlayerSetting.stallCountsToUpdateDynamicRebufferThreshold, heroPlayerSetting.extendedMinRebufferThresholdMs, heroPlayerSetting.allowedExtendedMinRebuffePeriodMs, heroPlayerSetting.frequentStallIntervalThresholdMs, heroPlayerSetting.globalStallCountsToUpdateDynamicRebuffer));
        map.put(EnumC132886Mp.LIVE_DEFAULT, new C132896Mq(1, heroPlayerSetting.extendedLiveRebufferThresholdMs, heroPlayerSetting.allowedExtendedRebufferPeriodMs, heroPlayerSetting.frequentBroadcasterStallIntervalThresholdMs, heroPlayerSetting.globalStallCountsToUpdateLiveDynamicRebuffer));
        map.put(EnumC132886Mp.LIVE_API_TIER, new C132896Mq(1, heroPlayerSetting.extendedApiTierLiveRebufferThresholdMs, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, heroPlayerSetting.frequentApiTierBroadcasterStallIntervalThresholdMs, heroPlayerSetting.globalStallCountsToUpdateLiveDynamicRebuffer));
        map.put(EnumC132886Mp.LIVE_PREMIUM_TIER, new C132896Mq(1, heroPlayerSetting.extendedPremiumTierLiveRebufferThresholdMs, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, heroPlayerSetting.frequentPremiumTierBroadcasterStallIntervalThresholdMs, heroPlayerSetting.globalStallCountsToUpdateLiveDynamicRebuffer));
    }
}
