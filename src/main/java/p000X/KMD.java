package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* loaded from: classes8.dex */
public final class KMD implements InterfaceC44170KsE {
    public int A00;
    public int A01;
    public SpotlightItem A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMD) {
                KMD kmd = (KMD) obj;
                if (!C24750yX.areEqual(this.A02, kmd.A02) || this.A00 != kmd.A00 || this.A01 != kmd.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((C18N.A06(this.A02) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpotlightItemClicked(spotlightItem=");
        AbstractC36440HSv.A1F(sbA0k, this.A02);
        sbA0k.append(this.A00);
        sbA0k.append(", maxIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
