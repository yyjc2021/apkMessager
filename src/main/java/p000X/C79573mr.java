package p000X;

import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* renamed from: X.3mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79573mr {
    public final int A00;
    public final int A01;
    public final C54312bV A02;
    public final List A03;

    public C79573mr(C54312bV c54312bV, List list, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = c54312bV;
        this.A03 = list;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C79573mr)) {
            return false;
        }
        C79573mr c79573mr = (C79573mr) obj;
        return c79573mr.A01 == this.A01 && c79573mr.A00 == this.A00 && c79573mr.A02 == this.A02 && Objects.equal(c79573mr.A03, this.A03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03});
    }

    public String toString() {
        String str = String.format(Locale.ENGLISH, "start: %d, end: %d, formatter: %s, formatDelimiterRanges %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03}, 4));
        C24750yX.A0C(str);
        return str;
    }
}
