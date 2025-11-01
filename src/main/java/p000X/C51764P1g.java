package p000X;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.P1g */
/* loaded from: classes10.dex */
public final class C51764P1g extends C0JW implements Comparable {
    public static final C53977QkE A03 = new C53977QkE();
    public long A00;
    public long A01;
    public TimeUnit A02;

    public C51764P1g(TimeUnit timeUnit, long j, long j2) {
        C24750yX.A0G(timeUnit, 3);
        this.A01 = j;
        this.A00 = j2;
        this.A02 = timeUnit;
        if (j > 0 && j2 > 0 && j >= j2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0j("startTime: ", " is not less than endTime: ", j, j2));
        }
    }

    public final long A00(TimeUnit timeUnit) {
        return A01(timeUnit) - Math.max(0L, A02(timeUnit));
    }

    public final long A01(TimeUnit timeUnit) {
        long j = this.A00;
        if (j < 0) {
            return -1L;
        }
        return timeUnit.convert(j, this.A02);
    }

    public final long A02(TimeUnit timeUnit) {
        long j = this.A01;
        if (j < 0) {
            return -1L;
        }
        return timeUnit.convert(j, this.A02);
    }

    public final JSONObject A03() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("startTime", this.A01);
        jSONObjectA15.put("endTime", this.A00);
        jSONObjectA15.put("timeUnit", C53977QkE.A02(this.A02));
        return jSONObjectA15;
    }

    public final boolean A04(C51764P1g c51764P1g, boolean z) {
        C24750yX.A0G(c51764P1g, 0);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (!A05(timeUnit, c51764P1g.A02(timeUnit), z) && ((!A05(timeUnit, c51764P1g.A01(timeUnit), z) || (z && c51764P1g.A01(timeUnit) == A02(timeUnit))) && !c51764P1g.A05(timeUnit, A02(timeUnit), z))) {
            if (!c51764P1g.A05(timeUnit, A01(timeUnit), z)) {
                return false;
            }
            if (z && A01(timeUnit) == c51764P1g.A02(timeUnit)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A05(TimeUnit timeUnit, long j, boolean z) {
        if (j < 0) {
            return false;
        }
        long jA02 = A02(timeUnit);
        if (!z ? j < jA02 || j > A01(timeUnit) : j < jA02 || j >= A01(timeUnit)) {
            if (A01(timeUnit) >= 0 || j < A02(timeUnit)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C51764P1g c51764P1g = (C51764P1g) obj;
        C24750yX.A0G(c51764P1g, 0);
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jA02 = A02(timeUnit);
        long jA022 = c51764P1g.A02(timeUnit);
        if (jA02 == -1) {
            jA02 = Long.MIN_VALUE;
        }
        if (jA022 == -1) {
            jA022 = Long.MIN_VALUE;
        }
        int iA01 = C24750yX.A01(jA02, jA022);
        if (iA01 != 0) {
            return iA01;
        }
        long jA01 = A01(timeUnit);
        long jA012 = c51764P1g.A01(timeUnit);
        if (jA01 == -1) {
            jA01 = Long.MAX_VALUE;
        }
        if (jA012 == -1) {
            jA012 = Long.MAX_VALUE;
        }
        return C24750yX.A01(jA01, jA012);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C51764P1g c51764P1g = (C51764P1g) obj;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                if (A02(timeUnit) != c51764P1g.A02(timeUnit) || A01(timeUnit) != c51764P1g.A01(timeUnit)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        return Arrays.hashCode(AbstractC93754aD.A1a(A02(timeUnit), A01(timeUnit)));
    }

    public String toString() {
        try {
            String string = A03().toString();
            C24750yX.A0F(string);
            return string;
        } catch (JSONException unused) {
            return "";
        }
    }
}
