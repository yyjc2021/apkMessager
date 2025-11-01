package p000X;

import com.google.common.base.Absent;
import com.google.common.base.Optional;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8MA */
/* loaded from: classes5.dex */
public final class C8MA {
    public static volatile C1q6 A0B;
    public static volatile Optional A0C;
    public static volatile Optional A0D;
    public final C1q6 A00;
    public final Optional A01;
    public final Optional A02;
    public final String A03;
    public final String A04;
    public final Set A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C8MA(C1q6 c1q6, Optional optional, Optional optional2, String str, String str2, Set set, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A06 = z;
        if (str == null) {
            C2N6.A07(str, "id");
            throw C0RU.createAndThrow();
        }
        this.A03 = str;
        this.A00 = c1q6;
        this.A07 = z2;
        this.A01 = optional;
        this.A04 = str2;
        this.A08 = z3;
        this.A09 = z4;
        this.A0A = z5;
        this.A02 = optional2;
        this.A05 = Collections.unmodifiableSet(set);
    }

    private Optional A01() {
        if (this.A05.contains("screenVideoSsrc")) {
            return this.A01;
        }
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    Absent absent = Absent.INSTANCE;
                    C24750yX.A0C(absent);
                    A0C = absent;
                }
            }
        }
        return A0C;
    }

    public C1q6 A00() {
        if (this.A05.contains("participantState")) {
            return this.A00;
        }
        if (A0B == null) {
            synchronized (this) {
                if (A0B == null) {
                    A0B = C1q6.UNKNOWN;
                }
            }
        }
        return A0B;
    }

    public Optional A02() {
        if (this.A05.contains("videoSsrc")) {
            return this.A02;
        }
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    Absent absent = Absent.INSTANCE;
                    C24750yX.A0C(absent);
                    A0D = absent;
                }
            }
        }
        return A0D;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8MA) {
                C8MA c8ma = (C8MA) obj;
                if (this.A06 != c8ma.A06 || !C24750yX.areEqual(this.A03, c8ma.A03) || A00() != c8ma.A00() || this.A07 != c8ma.A07 || !C24750yX.areEqual(A01(), c8ma.A01()) || !C24750yX.areEqual(this.A04, c8ma.A04) || this.A08 != c8ma.A08 || this.A09 != c8ma.A09 || this.A0A != c8ma.A0A || !C24750yX.areEqual(A02(), c8ma.A02())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A02(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A04, C2N6.A04(A01(), C2N6.A02((C2N6.A04(this.A03, C2N6.A05(this.A06)) * 31) + AbstractC165647oU.A08(A00()), this.A07))), this.A08), this.A09), this.A0A));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FbWebrtcParticipantInfo{audioOn=");
        sb.append(this.A06);
        sb.append(", id=");
        sb.append(this.A03);
        sb.append(", participantState=");
        sb.append(A00());
        sb.append(", screenVideoOn=");
        sb.append(this.A07);
        sb.append(", screenVideoSsrc=");
        sb.append(A01());
        sb.append(", videoCname=");
        sb.append(this.A04);
        sb.append(", videoOn=");
        sb.append(this.A08);
        sb.append(", videoPausedDownlink=");
        sb.append(this.A09);
        sb.append(", videoPausedUplink=");
        sb.append(this.A0A);
        sb.append(", videoSsrc=");
        sb.append(A02());
        sb.append("}");
        return sb.toString();
    }
}
