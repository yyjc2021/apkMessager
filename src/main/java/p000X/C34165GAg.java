package p000X;

import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.GAg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34165GAg {
    public MontageStickerOverlayBounds A00;
    public String A01;
    public String A02;
    public Set A03 = AnonymousClass001.A0x();

    public void A00(MontageStickerOverlayBounds montageStickerOverlayBounds) {
        this.A00 = montageStickerOverlayBounds;
        if (montageStickerOverlayBounds == null) {
            C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
            throw C0RU.createAndThrow();
        }
        if (this.A03.contains("montageStickerOverlayBounds")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("montageStickerOverlayBounds");
    }
}
