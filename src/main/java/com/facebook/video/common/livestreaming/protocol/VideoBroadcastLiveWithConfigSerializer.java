package com.facebook.video.common.livestreaming.protocol;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class VideoBroadcastLiveWithConfigSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new VideoBroadcastLiveWithConfigSerializer(), VideoBroadcastLiveWithConfig.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A0k();
        c4mk.A0m();
        throw AnonymousClass001.A0R("isUseRtmpDimensionsForLiveSwapEnabled");
    }
}
