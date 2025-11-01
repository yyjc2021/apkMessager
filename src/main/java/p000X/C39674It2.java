package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.It2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39674It2 extends J1D {
    public boolean A00 = false;

    public C39674It2() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39674It2) && this.A00 == ((C39674It2) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("Accepted(didClickAccept=", ')', this.A00);
    }
}
