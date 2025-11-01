package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;

/* renamed from: X.JAg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40337JAg {
    public ImageAspectRatio A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public boolean A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40337JAg) {
                C40337JAg c40337JAg = (C40337JAg) obj;
                if (!C24750yX.areEqual(this.A03, c40337JAg.A03) || !C24750yX.areEqual(this.A02, c40337JAg.A02) || !C24750yX.areEqual(this.A04, c40337JAg.A04) || this.A00 != c40337JAg.A00 || !C24750yX.areEqual(this.A01, c40337JAg.A01) || this.A05 != c40337JAg.A05 || this.A06 != c40337JAg.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A01, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))))), this.A05), this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineTopicalResultsUiState(title=");
        sbA0k.append(this.A03);
        sbA0k.append(", subtitle=");
        sbA0k.append(this.A02);
        sbA0k.append(", images=");
        sbA0k.append(this.A04);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", promptBarPlaceholderText=");
        sbA0k.append(this.A01);
        sbA0k.append(", alwaysShowPromptBarGenerateButton=");
        sbA0k.append(this.A05);
        sbA0k.append(", showLongPressTooltip=");
        return AbstractC36440HSv.A0i(sbA0k, this.A06);
    }
}
