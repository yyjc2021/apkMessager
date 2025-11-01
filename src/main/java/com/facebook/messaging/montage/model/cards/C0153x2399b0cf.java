package com.facebook.messaging.montage.model.cards;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.google.common.base.Throwables;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.ECJ;
import p000X.ECK;

/* renamed from: com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds_MontageStickerOverlayBoundsBuilderDeserializer */
/* loaded from: classes7.dex */
public class C0153x2399b0cf extends FbJsonDeserializer {
    public static Map A00;

    public C0153x2399b0cf() {
        this.A00 = MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x001b. Please report as an issue. */
    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (C0153x2399b0cf.class) {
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
                    case -1539951675:
                        if (str.equals("bound_width")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class, "setWidth", new Class[]{Double.TYPE});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -926856440:
                        if (str.equals("bound_height")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class, "setHeight", new Class[]{Double.TYPE});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case -807742177:
                        if (str.equals("bound_rotation")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class, "setRotation", new Class[]{Double.TYPE});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 70311415:
                        if (str.equals("bound_x")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class, "setBoundX", new Class[]{Double.TYPE});
                            A00.put(str, fbJsonFieldA0B);
                            break;
                        }
                        fbJsonFieldA0B = null;
                        break;
                    case 70311416:
                        if (str.equals("bound_y")) {
                            fbJsonFieldA0B = ECK.A0K(MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder.class, "setBoundY", new Class[]{Double.TYPE});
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
