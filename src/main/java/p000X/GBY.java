package p000X;

import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GBY {
    public double A00;
    public MontageStickerOverlayBounds A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A09;
    public String A0A;
    public Set A0B = AnonymousClass001.A0x();
    public String A08 = "";

    public GBY A00(MontageStickerOverlayBounds montageStickerOverlayBounds) {
        this.A01 = montageStickerOverlayBounds;
        C2N6.A07(montageStickerOverlayBounds, "montageStickerOverlayBounds");
        if (!this.A0B.contains("montageStickerOverlayBounds")) {
            HashSet hashSetA0y = C18N.A0y(this.A0B);
            this.A0B = hashSetA0y;
            hashSetA0y.add("montageStickerOverlayBounds");
        }
        return this;
    }
}
