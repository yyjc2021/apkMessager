package p000X;

import android.view.ViewOutlineProvider;

/* loaded from: classes8.dex */
public final class JA5 {
    public int A00;
    public int A01;
    public long A02;
    public ViewOutlineProvider A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA5) {
                JA5 ja5 = (JA5) obj;
                if (this.A02 != ja5.A02 || !C24750yX.areEqual(this.A03, ja5.A03) || this.A00 != ja5.A00 || this.A01 != ja5.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A03, AbstractC22358AkJ.A03(this.A02)) + this.A00) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShadowStyleItemParams(elevation=");
        AbstractC36439HSu.A0t(this.A02, sbA0k);
        sbA0k.append(", outlineProvider=");
        sbA0k.append(this.A03);
        sbA0k.append(", ambientShadowColor=");
        sbA0k.append(this.A00);
        sbA0k.append(", spotShadowColor=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
