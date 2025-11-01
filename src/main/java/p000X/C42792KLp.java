package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;

/* renamed from: X.KLp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42792KLp implements InterfaceC44167KsB {
    public int A00;
    public int A01;
    public SpotlightItem A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42792KLp) {
                C42792KLp c42792KLp = (C42792KLp) obj;
                if (!C24750yX.areEqual(this.A02, c42792KLp.A02) || this.A00 != c42792KLp.A00 || this.A01 != c42792KLp.A01 || this.A03 != c42792KLp.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((C18N.A06(this.A02) + this.A00) * 31) + this.A01) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpotlightItemClicked(spotlightItem=");
        AbstractC36440HSv.A1F(sbA0k, this.A02);
        sbA0k.append(this.A00);
        sbA0k.append(", maxIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", isMEmu=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
