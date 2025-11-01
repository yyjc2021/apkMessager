package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* loaded from: classes6.dex */
public final class BVA extends C0JW implements E6P {
    public final Collection A00;
    public final List A01;
    public final boolean A02;
    public final boolean A03;

    @NeverInline
    public BVA(Collection collection, List list, boolean z, boolean z2) {
        C18P.A1I(list, collection);
        this.A01 = list;
        this.A00 = collection;
        this.A03 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVA) {
                BVA bva = (BVA) obj;
                if (!C24750yX.areEqual(this.A01, bva.A01) || !C24750yX.areEqual(this.A00, bva.A00) || this.A03 != bva.A03 || this.A02 != bva.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, C18N.A06(this.A01)), this.A03), this.A02);
    }
}
