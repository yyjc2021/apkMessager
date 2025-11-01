package com.facebook.video.common.livestreaming.protocol;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes10.dex */
public class VideoBroadcastVideoStreamingConfigSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new VideoBroadcastVideoStreamingConfigSerializer(), VideoBroadcastVideoStreamingConfig.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A0k();
        c4mk.A0m();
        throw AnonymousClass001.A0R(Property.ICON_TEXT_FIT_WIDTH);
    }
}
