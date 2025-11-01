package p000X;

import java.time.LocalTime;
import kotlinx.datetime.LocalTime$Companion;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable(with = C55078RZr.class)
/* loaded from: classes10.dex */
public final class RKK implements Comparable {
    public static final RKK A01;
    public static final RKK A02;
    public static final LocalTime$Companion Companion = new LocalTime$Companion();
    public LocalTime A00;

    static {
        LocalTime localTime = LocalTime.MIN;
        C24750yX.A0D(localTime);
        RKK rkk = new RKK();
        rkk.A00 = localTime;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = rkk;
        LocalTime localTime2 = LocalTime.MAX;
        C24750yX.A0D(localTime2);
        RKK rkk2 = new RKK();
        rkk2.A00 = localTime2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = rkk2;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKK rkk = (RKK) obj;
        C24750yX.A0G(rkk, 0);
        return this.A00.compareTo(rkk.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof RKK) && C24750yX.areEqual(this.A00, ((RKK) obj).A00);
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }
}
