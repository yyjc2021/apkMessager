package com.facebook.messaging.montage.model.cards;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class MontageStickerAnimationAssetSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MontageStickerAnimationAssetSerializer(), MontageStickerAnimationAsset.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MontageStickerAnimationAsset montageStickerAnimationAsset = (MontageStickerAnimationAsset) obj;
        if (montageStickerAnimationAsset == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "type", montageStickerAnimationAsset.A03);
        AbstractC39481nm.A0E(c4mk, "asset_id", montageStickerAnimationAsset.A01);
        AbstractC39481nm.A0E(c4mk, "keyframe_uri", montageStickerAnimationAsset.A02);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageStickerAnimationAsset.A00, "sticker_bounds");
        c4mk.A0j();
    }
}
