package p000X;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import kotlinx.datetime.LocalDate$Companion;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable(with = C55076RZp.class)
/* loaded from: classes10.dex */
public final class RKJ implements Comparable {
    public static final RKJ A01;
    public static final RKJ A02;
    public static final LocalDate$Companion Companion = new LocalDate$Companion();
    public LocalDate A00;

    static {
        LocalDate localDate = LocalDate.MIN;
        C24750yX.A0D(localDate);
        RKJ rkj = new RKJ();
        rkj.A00 = localDate;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = rkj;
        LocalDate localDate2 = LocalDate.MAX;
        C24750yX.A0D(localDate2);
        RKJ rkj2 = new RKJ();
        rkj2.A00 = localDate2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = rkj2;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKJ rkj = (RKJ) obj;
        C24750yX.A0G(rkj, 0);
        return this.A00.compareTo((ChronoLocalDate) rkj.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof RKJ) && C24750yX.areEqual(this.A00, ((RKJ) obj).A00);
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
