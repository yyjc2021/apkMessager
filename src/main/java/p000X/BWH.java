package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BWH extends C0JW implements InterfaceC21900AcK {
    public String A00 = "";

    public BWH() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BWH) && C24750yX.areEqual(this.A00, ((BWH) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
