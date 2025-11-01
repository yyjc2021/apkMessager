package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.IqV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39528IqV extends J10 {
    public boolean A00 = false;

    public C39528IqV() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39528IqV) && this.A00 == ((C39528IqV) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("NoInput(isStartingWithMemuOnboarding=", ')', this.A00);
    }
}
