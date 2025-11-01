package p000X;

import kotlinx.datetime.DateTimeUnit$TimeBased$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = HH8.class)
/* renamed from: X.HLf */
/* loaded from: classes7.dex */
public final class C36255HLf extends GHU {
    public static final DateTimeUnit$TimeBased$Companion Companion = new DateTimeUnit$TimeBased$Companion();
    public final long A00;
    public final long A01;
    public final String A02;

    public C36255HLf(long j) {
        String str;
        this.A00 = j;
        if (j <= 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0X("Unit duration must be positive, but was ", j, " ns."));
        }
        long j2 = 3600000000000L;
        if (j % 3600000000000L == 0) {
            str = "HOUR";
        } else {
            j2 = 60000000000L;
            if (j % 60000000000L != 0) {
                if (j % 1000000000 == 0) {
                    this.A02 = "SECOND";
                    j2 = 1000000000;
                } else if (j % 1000000 == 0) {
                    this.A02 = "MILLISECOND";
                    j2 = 1000000;
                } else if (j % 1000 != 0) {
                    this.A02 = "NANOSECOND";
                    this.A01 = j;
                } else {
                    this.A02 = "MICROSECOND";
                    j2 = 1000;
                }
                j /= j2;
                this.A01 = j;
            }
            str = "MINUTE";
        }
        this.A02 = str;
        j /= j2;
        this.A01 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C36255HLf) && this.A00 == ((C36255HLf) obj).A00;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        return ((int) j) ^ ((int) (j >> 32));
    }

    public String toString() {
        long j = this.A01;
        String str = this.A02;
        C24750yX.A0G(str, 1);
        if (j == 1) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(j);
        sbA0k.append('-');
        return AnonymousClass001.A0e(str, sbA0k);
    }
}
