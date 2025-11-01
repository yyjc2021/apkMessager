package p000X;

import android.graphics.RectF;

/* loaded from: classes6.dex */
public final class CZA {
    public RectF A00;
    public RectF A01;
    public RectF A02;
    public EnumC39895Iwe A03;
    public EnumC39880IwP A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CZA) {
                CZA cza = (CZA) obj;
                if (!C24750yX.areEqual(this.A02, cza.A02) || !C24750yX.areEqual(this.A01, cza.A01) || !C24750yX.areEqual(this.A00, cza.A00) || this.A04 != cza.A04 || this.A03 != cza.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A01, C18N.A06(this.A02)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TooltipPositionInfo(tooltipRect=");
        sbA0k.append(this.A02);
        sbA0k.append(", contentRect=");
        sbA0k.append(this.A01);
        sbA0k.append(", arrowRect=");
        sbA0k.append(this.A00);
        sbA0k.append(", tooltipPosition=");
        sbA0k.append(this.A04);
        sbA0k.append(", arrowLocation=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
