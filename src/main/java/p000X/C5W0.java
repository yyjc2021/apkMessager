package p000X;

import android.os.Parcelable;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.5W0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5W0 {
    public static volatile C2MA A0G;
    public static volatile C2LD A0H;
    public static volatile HeterogeneousMap A0I;
    public static volatile C1CS A0J;
    public final long A00;
    public final long A01;
    public final long A02;
    public final UserKey A03;
    public final Capabilities A04;
    public final Integer A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final C2MA A0B;
    public final C2LD A0C;
    public final HeterogeneousMap A0D;
    public final String A0E;
    public final Set A0F;

    public C5W0(C2MA c2ma, C2LD c2ld, UserKey userKey, Capabilities capabilities, HeterogeneousMap heterogeneousMap, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Set set, long j, long j2, long j3) {
        this.A0E = str;
        this.A06 = str2;
        if (str3 != null) {
            this.A07 = str3;
            this.A08 = str4;
            if (str5 != null) {
                this.A09 = str5;
                this.A0A = str6;
                this.A03 = userKey;
                this.A0B = c2ma;
                this.A04 = capabilities;
                this.A05 = num;
                this.A00 = j;
                this.A01 = j2;
                this.A02 = j3;
                this.A0D = heterogeneousMap;
                this.A0C = c2ld;
                this.A0F = Collections.unmodifiableSet(set);
                return;
            }
            C2N6.A07(str5, "authorProfPicUrl");
        } else {
            C2N6.A07(str3, "authorName");
        }
        throw C0RU.createAndThrow();
    }

    public C2MA A00() {
        if (this.A0F.contains("blockedByViewerStatus")) {
            return this.A0B;
        }
        if (A0G == null) {
            synchronized (this) {
                if (A0G == null) {
                    A0G = C2MA.NOT_BLOCKED;
                }
            }
        }
        return A0G;
    }

    public C2LD A01() {
        if (this.A0F.contains("reachabilityStatusType")) {
            return this.A0C;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = C2LD.A0L;
                }
            }
        }
        return A0H;
    }

    public HeterogeneousMap A02() {
        if (this.A0F.contains("metadata")) {
            return this.A0D;
        }
        if (A0I == null) {
            synchronized (this) {
                if (A0I == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0I = C35811gf.A02();
                }
            }
        }
        return A0I;
    }

    public C1CS A03() {
        if (this.A0F.contains("restrictionType")) {
            return null;
        }
        if (A0J == null) {
            synchronized (this) {
                if (A0J == null) {
                    A0J = C1CS.A05;
                }
            }
        }
        return A0J;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5W0) {
                C5W0 c5w0 = (C5W0) obj;
                if (!C24750yX.areEqual(this.A0E, c5w0.A0E) || !C24750yX.areEqual(this.A06, c5w0.A06) || !C24750yX.areEqual(this.A07, c5w0.A07) || !C24750yX.areEqual(this.A08, c5w0.A08) || !C24750yX.areEqual(this.A09, c5w0.A09) || !C24750yX.areEqual(this.A0A, c5w0.A0A) || !C24750yX.areEqual(this.A03, c5w0.A03) || A00() != c5w0.A00() || !C24750yX.areEqual(this.A04, c5w0.A04) || this.A05 != c5w0.A05 || this.A00 != c5w0.A00 || this.A01 != c5w0.A01 || this.A02 != c5w0.A02 || !C24750yX.areEqual(A02(), c5w0.A02()) || A01() != c5w0.A01() || A03() != c5w0.A03()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A03, C2N6.A04(this.A0A, C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A06, C2N6.A04(this.A0E, 1)))))));
        C2MA c2maA00 = A00();
        int iA042 = C2N6.A04(this.A04, (iA04 * 31) + (c2maA00 == null ? -1 : c2maA00.ordinal()));
        Integer num = this.A05;
        int iA043 = C2N6.A04(A02(), C2N6.A01(C2N6.A01(C2N6.A01((((iA042 * 31) + (num == null ? -1 : num.intValue())) * 31) + 1237, this.A00), this.A01), this.A02));
        C2LD c2ldA01 = A01();
        int iOrdinal = (iA043 * 31) + (c2ldA01 == null ? -1 : c2ldA01.ordinal());
        C1CS c1csA03 = A03();
        return (iOrdinal * 31) + (c1csA03 != null ? c1csA03.ordinal() : -1);
    }
}
