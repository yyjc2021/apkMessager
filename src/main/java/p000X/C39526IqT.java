package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* renamed from: X.IqT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39526IqT extends J10 {
    public int A00;
    public int A01;
    public SpotlightItem A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39526IqT) {
                C39526IqT c39526IqT = (C39526IqT) obj;
                if (!C24750yX.areEqual(this.A02, c39526IqT.A02) || this.A00 != c39526IqT.A00 || this.A01 != c39526IqT.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((C18N.A06(this.A02) + this.A00) * 31) + this.A01) * 31) + AbstractC56782gY.A00();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Spotlight(spotlightItem=");
        AbstractC36440HSv.A1F(sbA0k, this.A02);
        sbA0k.append(this.A00);
        sbA0k.append(", maxIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", isStartingWithMemuOnboarding=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }
}
