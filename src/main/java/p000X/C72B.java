package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.72B, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C72B extends C0JW implements InterfaceC21900AcK {
    public boolean A00 = false;

    public C72B(boolean z) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C72B) && this.A00 == ((C72B) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public C72B() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
