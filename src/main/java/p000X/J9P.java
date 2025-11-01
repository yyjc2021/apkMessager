package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.List;

/* loaded from: classes8.dex */
public final class J9P {
    public SpotlightItem A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9P) {
                J9P j9p = (J9P) obj;
                if (!C24750yX.areEqual(this.A00, j9p.A00) || !C24750yX.areEqual(this.A01, j9p.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineTopicalGenerateResponse(spotlightItem=");
        sbA0k.append(this.A00);
        sbA0k.append(", images=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
