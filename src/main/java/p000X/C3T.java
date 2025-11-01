package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C3T extends CPX {
    public CPZ A00;

    public C3T(CPZ cpz) {
        C24750yX.A0G(cpz, 1);
        this.A00 = cpz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C3T) && C24750yX.areEqual(this.A00, ((C3T) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
