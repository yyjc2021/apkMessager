package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Set;

/* renamed from: X.4pM */
/* loaded from: classes4.dex */
public final class C101884pM {
    public static final C101884pM A09 = new C101884pM(C0RG.A00);
    public final long A00;
    public final long A01;
    public final C101794pD A02;
    public final Integer A03;
    public final Set A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    public C101884pM(C101884pM c101884pM) {
        C24750yX.A0G(c101884pM, 1);
        this.A06 = c101884pM.A06;
        this.A07 = c101884pM.A07;
        this.A02 = c101884pM.A02;
        this.A03 = c101884pM.A03;
        this.A05 = c101884pM.A05;
        this.A08 = c101884pM.A08;
        this.A04 = c101884pM.A04;
        this.A01 = c101884pM.A01;
        this.A00 = c101884pM.A00;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.areEqual(getClass(), obj.getClass())) {
            return false;
        }
        C101884pM c101884pM = (C101884pM) obj;
        if (this.A06 == c101884pM.A06 && this.A07 == c101884pM.A07 && this.A05 == c101884pM.A05 && this.A08 == c101884pM.A08 && this.A01 == c101884pM.A01 && this.A00 == c101884pM.A00 && C24750yX.areEqual(this.A02.A00, c101884pM.A02.A00) && this.A03 == c101884pM.A03) {
            return C24750yX.areEqual(this.A04, c101884pM.A04);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.A03;
        int iHashCode = (((((((((C5KN.A00(num).hashCode() + num.intValue()) * 31) + (this.A06 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A05 ? 1 : 0)) * 31) + (this.A08 ? 1 : 0)) * 31;
        long j = this.A01;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.A00;
        int iHashCode2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.A04.hashCode()) * 31;
        Object obj = this.A02.A00;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Constraints{requiredNetworkType=");
        Integer num = this.A03;
        sbA0k.append(num != null ? C5KN.A00(num) : StrictModeDI.empty);
        sbA0k.append(", requiresCharging=");
        sbA0k.append(this.A06);
        sbA0k.append(", requiresDeviceIdle=");
        sbA0k.append(this.A07);
        sbA0k.append(", requiresBatteryNotLow=");
        sbA0k.append(this.A05);
        sbA0k.append(", requiresStorageNotLow=");
        sbA0k.append(this.A08);
        sbA0k.append(", contentTriggerUpdateDelayMillis=");
        sbA0k.append(this.A01);
        sbA0k.append(", contentTriggerMaxDelayMillis=");
        sbA0k.append(this.A00);
        sbA0k.append(", contentUriTriggers=");
        sbA0k.append(this.A04);
        return AnonymousClass001.A0e(", }", sbA0k);
    }

    public C101884pM(Integer num) {
        C24750yX.A0G(num, 1);
        C18170lm c18170lm = C18170lm.A00;
        C24750yX.A0G(c18170lm, 8);
        this.A02 = new C101794pD(null);
        this.A03 = num;
        this.A06 = false;
        this.A07 = false;
        this.A05 = false;
        this.A08 = false;
        this.A01 = -1L;
        this.A00 = -1L;
        this.A04 = c18170lm;
    }

    public C101884pM(C101794pD c101794pD, Integer num, Set set, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(c101794pD, 1);
        C24750yX.A0G(num, 2);
        C24750yX.A0G(set, 9);
        this.A02 = c101794pD;
        this.A03 = num;
        this.A06 = z;
        this.A07 = z2;
        this.A05 = z3;
        this.A08 = z4;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = set;
    }
}
