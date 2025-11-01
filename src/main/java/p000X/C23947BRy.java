package p000X;

/* renamed from: X.BRy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23947BRy extends C0JW {

    /* renamed from: $t */
    public final int f1069$t = 1;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C23947BRy(BTQ btq, BTQ btq2, BTQ btq3, boolean z, boolean z2, boolean z3) {
        this.A01 = btq;
        this.A02 = btq2;
        this.A00 = btq3;
        this.A04 = z;
        this.A05 = z2;
        this.A03 = z3;
    }

    public boolean equals(Object obj) {
        if (this.f1069$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23947BRy)) {
            return false;
        }
        C23947BRy c23947BRy = (C23947BRy) obj;
        return c23947BRy.f1069$t == 0 && this.A03 == c23947BRy.A03 && C24750yX.areEqual(this.A00, c23947BRy.A00) && C24750yX.areEqual(this.A02, c23947BRy.A02) && this.A05 == c23947BRy.A05;
    }

    public int hashCode() {
        if (this.f1069$t != 0) {
            return super.hashCode();
        }
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A03))), this.A05);
    }

    public String toString() {
        if (1 - this.f1069$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkSwitchInfo(lowLinkSetupResult=");
        sbA0k.append(this.A01);
        sbA0k.append(", mediumLinkSetupResult=");
        sbA0k.append(this.A02);
        sbA0k.append(", highLinkSetupResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", activeLowLinkLease=");
        sbA0k.append(this.A04);
        sbA0k.append(", activeMediumLinkLease=");
        sbA0k.append(this.A05);
        sbA0k.append(", activeHighLinkLease=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }

    public C23947BRy(CQ1 cq1, CharSequence charSequence, boolean z, boolean z2) {
        C24750yX.A0J(charSequence, cq1);
        this.A03 = z;
        this.A00 = charSequence;
        this.A02 = cq1;
        this.A05 = z2;
        charSequence = (z || charSequence.length() <= 0) ? null : charSequence;
        this.A01 = charSequence;
        this.A04 = AnonymousClass001.A1S(charSequence);
    }
}
