package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.CHl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25865CHl extends CQB {
    public boolean A00 = false;

    public C25865CHl() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25865CHl) && this.A00 == ((C25865CHl) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("ENDED(endedByUser=", ')', this.A00);
    }
}
