package p000X;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GL4 {
    public static volatile Integer A07;
    public final Boolean A00;
    public final Long A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final Integer A05;
    public final Set A06;

    public GL4(Boolean bool, Integer num, Long l, String str, String str2, String str3, Set set) {
        this.A05 = num;
        C2N6.A07(str, "deviceId");
        this.A02 = str;
        this.A03 = str2;
        C2N6.A07(l, "firstSeenTimestampMs");
        this.A01 = l;
        C2N6.A07(bool, "isCurrentDevice");
        this.A00 = bool;
        C2N6.A07(str3, "publicIdentityKey");
        this.A04 = str3;
        this.A06 = Collections.unmodifiableSet(set);
    }

    private Integer A00() {
        if (this.A06.contains("deviceEndpointType")) {
            return this.A05;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GL4) {
                GL4 gl4 = (GL4) obj;
                if (A00() != gl4.A00() || !C24750yX.areEqual(this.A02, gl4.A02) || !C24750yX.areEqual(this.A03, gl4.A03) || !C24750yX.areEqual(this.A01, gl4.A01) || !C24750yX.areEqual(this.A00, gl4.A00) || !C24750yX.areEqual(this.A04, gl4.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A00, C2N6.A04(this.A01, C2N6.A04(this.A03, C2N6.A04(this.A02, AbstractC165647oU.A09(A00()) + 31)))));
    }
}
