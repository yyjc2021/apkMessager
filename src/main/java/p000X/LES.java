package p000X;

import android.os.Bundle;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class LES implements InterfaceC50854OfQ {
    public final Float A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    @NeverInline
    public LES(Float f, boolean z, boolean z2) {
        this.A00 = f;
        this.A01 = z;
        this.A02 = z2;
        this.A03 = AnonymousClass001.A1T(f);
        this.A04 = f == null;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean AaM() {
        return this.A03;
    }

    @Override // p000X.OYW
    public boolean Ads() {
        return this.A04;
    }

    @Override // p000X.OYW
    public boolean Aq3() {
        return false;
    }

    @Override // p000X.InterfaceC50854OfQ
    public float ArP() {
        return 1.0f;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean BAf() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50854OfQ
    public Float BFA() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean BH5() {
        return this.A02;
    }

    @Override // p000X.OYW
    public boolean BP5() {
        return false;
    }

    @Override // p000X.OYW
    public Bundle DF0() {
        Bundle bundleA0G = C18N.A0G();
        Float f = this.A00;
        if (f != null) {
            bundleA0G.putFloat("start_anchor_height_fraction", f.floatValue());
        }
        bundleA0G.putBoolean("resist_dismiss_above_start_anchor", this.A01);
        bundleA0G.putBoolean("support_underlay", this.A02);
        return bundleA0G;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LES) {
                LES les = (LES) obj;
                if (!C24750yX.areEqual(this.A00, les.A00) || this.A01 != les.A01 || this.A02 != les.A02) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.OYW
    public String getName() {
        return "full_sheet_dialog";
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A00(this.A00) * 31, this.A01), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FullSheetDialogConfig(startAnchorHeightFraction=");
        sbA0k.append(this.A00);
        sbA0k.append(", resistDismissAboveStartAnchor=");
        sbA0k.append(this.A01);
        sbA0k.append(", supportUnderlay=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }

    public LES() {
        this(null, false, false);
    }
}
