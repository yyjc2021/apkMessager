package p000X;

import java.util.List;

/* renamed from: X.8KR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8KR extends C0JW {
    public static final C8KR A04 = new C8KR(null, C17700kr.A00, false);
    public int A00 = 0;
    public final BTS A01;
    public final List A02;
    public final boolean A03;

    public C8KR(BTS bts, List list, boolean z) {
        this.A02 = list;
        this.A03 = z;
        this.A01 = bts;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8KR) {
                C8KR c8kr = (C8KR) obj;
                if (!C24750yX.areEqual(this.A02, c8kr.A02) || this.A03 != c8kr.A03 || this.A00 != c8kr.A00 || !C24750yX.areEqual(this.A01, c8kr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(C18N.A06(this.A02), this.A03) + this.A00) * 31) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallControlsViewState(buttonsAndStateList=");
        sbA0k.append(this.A02);
        sbA0k.append(", animateOffScreen=");
        sbA0k.append(this.A03);
        sbA0k.append(", bottomInset=");
        sbA0k.append(this.A00);
        sbA0k.append(", optionalHeaderButton=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
