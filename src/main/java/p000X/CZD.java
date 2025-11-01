package p000X;

import java.util.List;

/* loaded from: classes6.dex */
public final class CZD {
    public int A00;
    public int A01;
    public int A02;
    public C36667HbG A03;
    public C36667HbG A04;
    public List A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZD) {
                CZD czd = (CZD) obj;
                if (!C24750yX.areEqual(this.A04, czd.A04) || !C24750yX.areEqual(this.A03, czd.A03) || !C24750yX.areEqual(this.A05, czd.A05) || this.A00 != czd.A00 || this.A01 != czd.A01 || this.A02 != czd.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A03, C18N.A06(this.A04))) + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VerticalSplitPaneLayoutData(topSectionRenderResult=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomSectionRenderResult=");
        sbA0k.append(this.A03);
        sbA0k.append(", detentPixels=");
        sbA0k.append(this.A05);
        sbA0k.append(", initialDetent=");
        sbA0k.append(this.A00);
        sbA0k.append(", topSectionMinHeight=");
        sbA0k.append(this.A01);
        sbA0k.append(", totalHeight=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
