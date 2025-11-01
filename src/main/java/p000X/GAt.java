package p000X;

import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GAt {
    public MontageStickerOverlayBounds A00;
    public String A01;
    public Set A04 = AnonymousClass001.A0x();
    public String A02 = "";
    public String A03 = "";

    public /* bridge */ /* synthetic */ void A00(MontageStickerOverlayBounds montageStickerOverlayBounds) {
        this.A00 = montageStickerOverlayBounds;
        C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
        if (this.A04.contains("montageStickerOverlayBounds")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("montageStickerOverlayBounds");
    }
}
