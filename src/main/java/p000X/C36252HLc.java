package p000X;

import kotlinx.datetime.DateTimeUnit$DayBased$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = HH6.class)
/* renamed from: X.HLc */
/* loaded from: classes7.dex */
public final class C36252HLc extends AbstractC36254HLe {
    public static final DateTimeUnit$DayBased$Companion Companion = new DateTimeUnit$DayBased$Companion();
    public int A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C36252HLc) && this.A00 == ((C36252HLc) obj).A00;
        }
        return true;
    }

    public int hashCode() {
        return this.A00 ^ 65536;
    }

    public String toString() {
        String str;
        int i = this.A00;
        if (i % 7 == 0) {
            i /= 7;
            str = "WEEK";
        } else {
            str = "DAY";
        }
        return i == 1 ? str : AbstractC10760Rg.A0Q(str, '-', i);
    }
}
