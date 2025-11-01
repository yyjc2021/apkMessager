package com.facebook.messaging.montage.model.cards;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;

/* loaded from: classes7.dex */
public class MontageReactionStickerSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new MontageReactionStickerSerializer(), MontageReactionSticker.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        MontageReactionSticker montageReactionSticker = (MontageReactionSticker) obj;
        if (montageReactionSticker == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        AbstractC39481nm.A0E(c4mk, "id", montageReactionSticker.A03);
        AbstractC39481nm.A0E(c4mk, "sticker_asset_id", montageReactionSticker.A05);
        AbstractC39481nm.A07(c4mk, abstractC90784Lo, "sticker_animation_asset_list", montageReactionSticker.A01);
        AbstractC39481nm.A0E(c4mk, "image_asset_url", montageReactionSticker.A04);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, montageReactionSticker.A00, "sticker_bounds");
        c4mk.A0j();
    }
}
