package p000X;

import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageReshareContentSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GL9 {
    public SXW A00;
    public FKS A01;
    public MontageStickerOverlayBounds A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public Set A09 = AnonymousClass001.A0x();

    public static MontageFeedbackOverlay A00(GL9 gl9, FKS fks) {
        gl9.A02(fks);
        return new MontageFeedbackOverlay(new MontageReshareContentSticker(gl9));
    }

    public void A01(SXW sxw) {
        this.A00 = sxw;
        if (sxw == null) {
            C2N6.A07(sxw, "storyCardType");
            throw C0RU.createAndThrow();
        }
        if (this.A09.contains("storyCardType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("storyCardType");
    }

    public void A02(FKS fks) {
        this.A01 = fks;
        if (fks == null) {
            C2N6.A07(fks, "contentType");
            throw C0RU.createAndThrow();
        }
        if (this.A09.contains("contentType")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A09);
        this.A09 = hashSetA0y;
        hashSetA0y.add("contentType");
    }
}
