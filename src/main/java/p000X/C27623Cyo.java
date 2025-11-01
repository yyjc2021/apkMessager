package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Cyo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27623Cyo {
    public boolean A00 = false;

    public C27623Cyo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C27623Cyo) && this.A00 == ((C27623Cyo) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("SergeantBuckleyDemoPrototypeConfig(isSergeantBuckleyDemoEnabled=", ')', this.A00);
    }
}
