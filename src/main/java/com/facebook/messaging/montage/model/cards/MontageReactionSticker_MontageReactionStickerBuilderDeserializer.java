package com.facebook.messaging.montage.model.cards;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.google.common.base.Throwables;
import java.util.List;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;
import p000X.ECK;

/* loaded from: classes7.dex */
public class MontageReactionSticker_MontageReactionStickerBuilderDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public MontageReactionSticker_MontageReactionStickerBuilderDeserializer() {
        this.A00 = MontageReactionSticker.MontageReactionStickerBuilder.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:52:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (MontageReactionSticker_MontageReactionStickerBuilderDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                switch (str.hashCode()) {
                    case -1712611956:
                        if (str.equals("sticker_asset_id")) {
                            fbJsonFieldA0B = ECK.A0K(MontageReactionSticker.MontageReactionStickerBuilder.class, "setStickerAssetId", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -1639539222:
                        if (str.equals("sticker_animation_asset_list")) {
                            fbJsonFieldA0B = FbJsonField.jsonField(MontageReactionSticker.MontageReactionStickerBuilder.class.getDeclaredMethod("setStickerAnimationAssetList", List.class), MontageStickerAnimationAsset.class, (AbstractC64452vz) null);
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3355:
                        if (str.equals("id")) {
                            fbJsonFieldA0B = ECK.A0K(MontageReactionSticker.MontageReactionStickerBuilder.class, "setId", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 846386620:
                        if (str.equals("image_asset_url")) {
                            fbJsonFieldA0B = ECK.A0K(MontageReactionSticker.MontageReactionStickerBuilder.class, "setImageAssetUrl", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1900313591:
                        if (str.equals("sticker_bounds")) {
                            fbJsonFieldA0B = ECK.A0K(MontageReactionSticker.MontageReactionStickerBuilder.class, "setStickerBounds", new Class[]{MontageStickerOverlayBounds.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    default:
                        fbJsonFieldA0B = null;
                        break;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
