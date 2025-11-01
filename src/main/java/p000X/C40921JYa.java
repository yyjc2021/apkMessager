package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JYa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40921JYa {
    public boolean A00 = false;

    public C40921JYa() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C40921JYa) && this.A00 == ((C40921JYa) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("ResponseComposerState(isEnabled=", ')', this.A00);
    }
}
