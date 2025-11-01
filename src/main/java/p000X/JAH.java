package p000X;

import java.util.Map;

/* loaded from: classes8.dex */
public final class JAH {
    public C40353JAw A00;
    public String A01;
    public String A02;
    public Map A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAH) {
                JAH jah = (JAH) obj;
                if (!C24750yX.areEqual(this.A00, jah.A00) || !C24750yX.areEqual(this.A03, jah.A03) || !C24750yX.areEqual(this.A01, jah.A01) || !C24750yX.areEqual(this.A02, jah.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A03, C18N.A06(this.A00)) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineEditCanvasResponse(image=");
        sbA0k.append(this.A00);
        sbA0k.append(", selectedSuggestions=");
        sbA0k.append(this.A03);
        sbA0k.append(", prompt=");
        sbA0k.append(this.A01);
        sbA0k.append(", referenceImageId=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
