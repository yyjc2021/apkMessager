package p000X;

import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GB1 {
    public MontageStickerOverlayBounds A00;
    public String A01;
    public String A02;
    public Set A05 = AnonymousClass001.A0x();
    public String A03 = "";
    public String A04 = "";

    public void A00(MontageStickerOverlayBounds montageStickerOverlayBounds) {
        this.A00 = montageStickerOverlayBounds;
        C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
        if (this.A05.contains("montageStickerOverlayBounds")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A05);
        this.A05 = hashSetA0y;
        hashSetA0y.add("montageStickerOverlayBounds");
    }
}
