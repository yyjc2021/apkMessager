package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.JAf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40336JAf {
    public int A00;
    public Drawable A01;
    public InterfaceC44797L6b A02;
    public AbstractC40094J0i A03;
    public AbstractC40095J0j A04;
    public AbstractC40096J0k A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40336JAf) {
                C40336JAf c40336JAf = (C40336JAf) obj;
                if (!C24750yX.areEqual(this.A04, c40336JAf.A04) || !C24750yX.areEqual(this.A03, c40336JAf.A03) || !C24750yX.areEqual(this.A05, c40336JAf.A05) || this.A00 != c40336JAf.A00 || !C24750yX.areEqual(this.A01, c40336JAf.A01) || !C24750yX.areEqual(this.A06, c40336JAf.A06) || !C24750yX.areEqual(this.A02, c40336JAf.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass001.A04(this.A06, (AbstractC36435HSq.A0C(AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A03, C18N.A06(this.A04))), this.A00) + AnonymousClass001.A00(this.A01)) * 31) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProfilePhotoStyleValues(roundingOptions=");
        sbA0k.append(this.A04);
        sbA0k.append(", borderOptions=");
        sbA0k.append(this.A03);
        sbA0k.append(", shadowOptions=");
        sbA0k.append(this.A05);
        sbA0k.append(", imageSizeDp=");
        sbA0k.append(this.A00);
        AbstractC36440HSv.A1R(sbA0k, ", backgroundColor=");
        sbA0k.append(", photoOverlay=");
        sbA0k.append(this.A01);
        sbA0k.append(", attributionLabel=");
        sbA0k.append(this.A06);
        AbstractC36440HSv.A1R(sbA0k, ", badgeAddOn=");
        sbA0k.append(", pressedStateVariant=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
