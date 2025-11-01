package com.facebook.photos.creativeediting.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class DoodleParamsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new DoodleParamsSerializer(), DoodleParams.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        DoodleParams doodleParams = (DoodleParams) obj;
        if (doodleParams == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", doodleParams.f3806id);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, doodleParams.overlayParams, "relative_image_overlay_params");
        c4mk.A0j();
    }
}
