package com.facebook.photos.creativeediting.model;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes9.dex */
public class StickerParamsSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new StickerParamsSerializer(), StickerParams.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        StickerParams stickerParams = (StickerParams) obj;
        if (stickerParams == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", stickerParams.f3807id);
        AbstractC39481nm.A0E(c4mk, "uniqueId", stickerParams.uniqueId);
        AbstractC39481nm.A0E(c4mk, "frameCreditText", stickerParams.frameCreditText);
        boolean z = stickerParams.isFlipped;
        c4mk.A16("isFlipped");
        c4mk.A1D(z);
        boolean z2 = stickerParams.isSelectable;
        c4mk.A16("isSelectable");
        c4mk.A1D(z2);
        boolean z3 = stickerParams.isFrameItem;
        c4mk.A16("isFrameItem");
        c4mk.A1D(z3);
        AbstractC39481nm.A0E(c4mk, "stickerType", stickerParams.stickerType);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, stickerParams.overlayParams, "relative_image_overlay_params");
        boolean z4 = stickerParams.forceStaticBurn;
        c4mk.A16("force_static_burn");
        c4mk.A1D(z4);
        c4mk.A0j();
    }
}
