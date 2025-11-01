package p000X;

import android.os.Bundle;

/* renamed from: X.O5p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49952O5p implements InterfaceC50854OfQ {
    public final float A00;
    public final boolean A01;

    public C49952O5p(float f, boolean z) {
        this.A00 = f;
        this.A01 = z;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean AaM() {
        return false;
    }

    @Override // p000X.OYW
    public boolean Ads() {
        return false;
    }

    @Override // p000X.OYW
    public boolean Aq3() {
        return false;
    }

    @Override // p000X.InterfaceC50854OfQ
    public float ArP() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean BAf() {
        return false;
    }

    @Override // p000X.InterfaceC50854OfQ
    public Float BFA() {
        return null;
    }

    @Override // p000X.InterfaceC50854OfQ
    public boolean BH5() {
        return this.A01;
    }

    @Override // p000X.OYW
    public boolean BP5() {
        return true;
    }

    @Override // p000X.OYW
    public Bundle DF0() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putFloat("height_fraction", this.A00);
        bundleA0G.putBoolean("support_underlay", this.A01);
        return bundleA0G;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C49952O5p) {
                C49952O5p c49952O5p = (C49952O5p) obj;
                if (Float.compare(this.A00, c49952O5p.A00) != 0 || this.A01 != c49952O5p.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.OYW
    public String getName() {
        return "wraps_content_dialog";
    }

    public int hashCode() {
        return AbstractC93734aB.A00(Float.floatToIntBits(this.A00) * 31, this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WrapsContentDialogConfig(heightFraction=");
        sbA0k.append(this.A00);
        sbA0k.append(", supportUnderlay=");
        return AbstractC36440HSv.A0i(sbA0k, this.A01);
    }
}
