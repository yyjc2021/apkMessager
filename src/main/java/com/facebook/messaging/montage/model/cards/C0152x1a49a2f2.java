package com.facebook.messaging.montage.model.cards;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;
import p000X.ECK;

/* renamed from: com.facebook.messaging.montage.model.cards.MontageStickerAnimationAsset_StickerAnimationAssetBuilderDeserializer */
/* loaded from: classes7.dex */
public class C0152x1a49a2f2 extends FbJsonDeserializer {
    public static Map A00;

    public C0152x1a49a2f2() {
        this.A00 = MontageStickerAnimationAsset.StickerAnimationAssetBuilder.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:49:0x001a. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (C0152x1a49a2f2.class) {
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
                    case -1934345189:
                        if (str.equals("keyframe_uri")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerAnimationAsset.StickerAnimationAssetBuilder.class, "setKeyframeUri", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -373202742:
                        if (str.equals("asset_id")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerAnimationAsset.StickerAnimationAssetBuilder.class, "setAssetId", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 3575610:
                        if (str.equals("type")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerAnimationAsset.StickerAnimationAssetBuilder.class, "setType", new Class[]{String.class});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 1900313591:
                        if (str.equals("sticker_bounds")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerAnimationAsset.StickerAnimationAssetBuilder.class, "setStickerBounds", new Class[]{MontageStickerOverlayBounds.class});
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
