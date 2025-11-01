package p000X;

import kotlinx.datetime.DateTimeUnit$MonthBased$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = HH7.class)
/* renamed from: X.HLd */
/* loaded from: classes7.dex */
public final class C36253HLd extends AbstractC36254HLe {
    public static final DateTimeUnit$MonthBased$Companion Companion = new DateTimeUnit$MonthBased$Companion();
    public final int A00;

    public C36253HLd(int i) {
        this.A00 = i;
        if (i <= 0) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Unit duration must be positive, but was ", " months.", i));
        }
    }

    public C36253HLd A00(int i) {
        long j = this.A00 * i;
        int i2 = (int) j;
        if (j == i2) {
            return new C36253HLd(i2);
        }
        throw new ArithmeticException();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C36253HLd) && this.A00 == ((C36253HLd) obj).A00;
        }
        return true;
    }

    public int hashCode() {
        return this.A00 ^ 131072;
    }

    public String toString() {
        String str;
        int i = this.A00;
        if (i % 1200 == 0) {
            i /= 1200;
            str = "CENTURY";
        } else if (i % 12 == 0) {
            i /= 12;
            str = "YEAR";
        } else if (i % 3 == 0) {
            i /= 3;
            str = "QUARTER";
        } else {
            str = "MONTH";
        }
        return i == 1 ? str : AbstractC10760Rg.A0Q(str, '-', i);
    }
}
