package p000X;

import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QNq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53551QNq {
    public InspirationOverlayPosition A00;
    public String A02;
    public Set A03 = AnonymousClass001.A0x();
    public String A01 = "";

    public void A00(InspirationOverlayPosition inspirationOverlayPosition) {
        this.A00 = inspirationOverlayPosition;
        C2N6.A07(inspirationOverlayPosition, "overlayPosition");
        if (this.A03.contains("overlayPosition")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add("overlayPosition");
    }
}
