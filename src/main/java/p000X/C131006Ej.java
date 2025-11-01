package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6Ej */
/* loaded from: classes4.dex */
public final class C131006Ej extends C0JW {
    public final Capabilities A00;
    public final HeterogeneousMap A01;
    public final C6ER A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;

    public C131006Ej(Capabilities capabilities, HeterogeneousMap heterogeneousMap, C6ER c6er, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(c6er, 6);
        C24750yX.A0G(heterogeneousMap, 7);
        this.A04 = z;
        this.A05 = z2;
        this.A06 = z3;
        this.A03 = z4;
        this.A00 = capabilities;
        this.A02 = c6er;
        this.A01 = heterogeneousMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C131006Ej) {
                C131006Ej c131006Ej = (C131006Ej) obj;
                if (this.A04 != c131006Ej.A04 || this.A05 != c131006Ej.A05 || this.A06 != c131006Ej.A06 || this.A03 != c131006Ej.A03 || !C24750yX.areEqual(this.A00, c131006Ej.A00) || this.A02 != c131006Ej.A02 || !C24750yX.areEqual(this.A01, c131006Ej.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((AbstractC56782gY.A02(this.A04) * 31) + AbstractC56782gY.A02(this.A05)) * 31) + AbstractC56782gY.A02(this.A06)) * 31) + AbstractC56782gY.A02(this.A03)) * 31) + this.A00.hashCode()) * 31) + this.A02.hashCode()) * 31) + this.A01.hashCode();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C131006Ej() {
        Capabilities capabilities = Capabilities.A02;
        C6ER c6er = C6ER.A05;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        this(capabilities, C35811gf.A02(), c6er, false, false, false, false);
    }
}
