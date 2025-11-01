package p000X;

import java.io.Serializable;

/* loaded from: classes6.dex */
public final class BWR extends C0JW implements Serializable {
    public boolean active;
    public BWS sticker;
    public String urlWithFallback;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWR) {
                BWR bwr = (BWR) obj;
                if (!C24750yX.areEqual(this.sticker, bwr.sticker) || this.active != bwr.active || !C24750yX.areEqual(this.urlWithFallback, bwr.urlWithFallback)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18N.A06(this.sticker), this.active) + C18P.A05(this.urlWithFallback);
    }
}
