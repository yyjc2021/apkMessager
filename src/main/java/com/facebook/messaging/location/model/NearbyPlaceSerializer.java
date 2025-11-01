package com.facebook.messaging.location.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class NearbyPlaceSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new NearbyPlaceSerializer(), NearbyPlace.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (obj == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        c4mk.A0j();
    }
}
