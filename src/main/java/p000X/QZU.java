package p000X;

import com.facebook.inspiration.model.InspirationPreviewBounds;
import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QZU {
    public PersistableRect A00;
    public PersistableRect A01;
    public Set A02;

    public QZU(InspirationPreviewBounds inspirationPreviewBounds) {
        this.A02 = AnonymousClass001.A0x();
        C2N6.A06(inspirationPreviewBounds);
        if (inspirationPreviewBounds == null) {
            throw AnonymousClass001.A0R("getOriginalDisplayRect");
        }
        this.A00 = inspirationPreviewBounds.A00;
        this.A01 = inspirationPreviewBounds.A01;
        this.A02 = C18N.A0y(inspirationPreviewBounds.A02);
    }

    public void A00(PersistableRect persistableRect) {
        this.A00 = persistableRect;
        C2N6.A07(persistableRect, "originalDisplayRect");
        if (this.A02.contains("originalDisplayRect")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A02);
        this.A02 = hashSetA0y;
        hashSetA0y.add("originalDisplayRect");
    }

    public void A01(PersistableRect persistableRect) {
        this.A01 = persistableRect;
        C2N6.A07(persistableRect, "preview");
        if (this.A02.contains("preview")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A02);
        this.A02 = hashSetA0y;
        hashSetA0y.add("preview");
    }

    public QZU() {
        this.A02 = AnonymousClass001.A0x();
    }
}
