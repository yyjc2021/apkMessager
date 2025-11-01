package p000X;

/* renamed from: X.3Js, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C70193Js {
    public final C4I8 A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final String A05;

    public C70193Js(C4I8 c4i8, Object obj, String str, boolean z, boolean z2, boolean z3) {
        this.A01 = obj;
        this.A00 = c4i8;
        this.A03 = z;
        this.A02 = z2;
        this.A04 = z3;
        this.A05 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70193Js) {
                C70193Js c70193Js = (C70193Js) obj;
                if (!C24750yX.areEqual(this.A01, c70193Js.A01) || !C24750yX.areEqual(this.A00, c70193Js.A00) || this.A03 != c70193Js.A03 || this.A02 != c70193Js.A02 || this.A04 != c70193Js.A04 || !C24750yX.areEqual(this.A05, c70193Js.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, C18N.A06(this.A01)), this.A03), this.A02), this.A04);
        String str = this.A05;
        return iA01 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PendingStateUpdate(stateId=");
        sbA0k.append(this.A01);
        sbA0k.append(", updater=");
        sbA0k.append(this.A00);
        sbA0k.append(", isLayoutState=");
        sbA0k.append(this.A03);
        sbA0k.append(", isAsync=");
        sbA0k.append(this.A02);
        sbA0k.append(", isLazy=");
        sbA0k.append(this.A04);
        sbA0k.append(", attribution=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }
}
