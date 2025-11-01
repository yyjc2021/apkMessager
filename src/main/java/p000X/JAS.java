package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;

/* loaded from: classes8.dex */
public final class JAS {
    public ImageAspectRatio A00;
    public InterfaceC44180KsO A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAS) {
                JAS jas = (JAS) obj;
                if (!C24750yX.areEqual(this.A01, jas.A01) || this.A00 != jas.A00 || !C24750yX.areEqual(this.A02, jas.A02) || this.A03 != jas.A03 || this.A04 != jas.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A00, C18N.A06(this.A01))), this.A03), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasIcebreakerUiState(suggestions=");
        sbA0k.append(this.A01);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", promptBarPlaceholder=");
        sbA0k.append(this.A02);
        sbA0k.append(", alwaysShowPromptBarGenerateButton=");
        sbA0k.append(this.A03);
        sbA0k.append(", isUpsellBannerVisible=");
        return AbstractC36440HSv.A0i(sbA0k, this.A04);
    }
}
