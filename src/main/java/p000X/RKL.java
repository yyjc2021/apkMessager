package p000X;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import kotlinx.datetime.LocalDateTime$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = C55077RZq.class)
/* loaded from: classes10.dex */
public final class RKL implements Comparable {
    public static final RKL A01;
    public static final RKL A02;
    public static final LocalDateTime$Companion Companion = new LocalDateTime$Companion();
    public final LocalDateTime A00;

    static {
        LocalDateTime localDateTime = LocalDateTime.MIN;
        C24750yX.A0D(localDateTime);
        A02 = new RKL(localDateTime);
        LocalDateTime localDateTime2 = LocalDateTime.MAX;
        C24750yX.A0D(localDateTime2);
        A01 = new RKL(localDateTime2);
    }

    public RKL(LocalDateTime localDateTime) {
        C24750yX.A0G(localDateTime, 1);
        this.A00 = localDateTime;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        RKL rkl = (RKL) obj;
        C24750yX.A0G(rkl, 0);
        return this.A00.compareTo((ChronoLocalDateTime<?>) rkl.A00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof RKL) && C24750yX.areEqual(this.A00, ((RKL) obj).A00);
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
