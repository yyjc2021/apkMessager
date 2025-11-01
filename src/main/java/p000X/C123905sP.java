package p000X;

import java.util.List;

/* renamed from: X.5sP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123905sP {
    public int A00;
    public long A01;
    public long A02;
    public Integer A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final long A08;
    public final long A09;
    public final long A0A;
    public final C101884pM A0B;
    public final C101854pJ A0C;
    public final EnumC101844pI A0D;
    public final String A0E;
    public final List A0F;
    public final List A0G;

    public C123905sP(C101884pM c101884pM, C101854pJ c101854pJ, EnumC101844pI enumC101844pI, Integer num, String str, List list, List list2, int i, int i2, int i3, int i4, long j, long j2, long j3, long j4, long j5, long j6) {
        C18Q.A0W(str, enumC101844pI, c101854pJ);
        AbstractC93764aE.A0l(9, num, list, list2);
        this.A0E = str;
        this.A0D = enumC101844pI;
        this.A0C = c101854pJ;
        this.A08 = j;
        this.A09 = j2;
        this.A07 = j3;
        this.A0B = c101884pM;
        this.A05 = i;
        this.A03 = num;
        this.A01 = j4;
        this.A02 = j5;
        this.A00 = i2;
        this.A04 = i3;
        this.A0A = j6;
        this.A06 = i4;
        this.A0G = list;
        this.A0F = list2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C123905sP) {
                C123905sP c123905sP = (C123905sP) obj;
                if (!C24750yX.areEqual(this.A0E, c123905sP.A0E) || this.A0D != c123905sP.A0D || !C24750yX.areEqual(this.A0C, c123905sP.A0C) || this.A08 != c123905sP.A08 || this.A09 != c123905sP.A09 || this.A07 != c123905sP.A07 || !C24750yX.areEqual(this.A0B, c123905sP.A0B) || this.A05 != c123905sP.A05 || this.A03 != c123905sP.A03 || this.A01 != c123905sP.A01 || this.A02 != c123905sP.A02 || this.A00 != c123905sP.A00 || this.A04 != c123905sP.A04 || this.A0A != c123905sP.A0A || this.A06 != c123905sP.A06 || !C24750yX.areEqual(this.A0G, c123905sP.A0G) || !C24750yX.areEqual(this.A0F, c123905sP.A0F)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AnonymousClass002.A03(this.A0B, AnonymousClass002.A01(this.A07, AnonymousClass002.A01(this.A09, AnonymousClass002.A01(this.A08, AnonymousClass002.A03(this.A0C, AnonymousClass002.A03(this.A0D, AbstractC93734aB.A03(this.A0E))))))) + this.A05) * 31;
        int iIntValue = this.A03.intValue();
        return C18N.A07(this.A0F, AnonymousClass002.A03(this.A0G, (AnonymousClass002.A01(this.A0A, (((AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, AbstractC93754aD.A05(1 != iIntValue ? "EXPONENTIAL" : "LINEAR", iIntValue, iA03))) + this.A00) * 31) + this.A04) * 31) + this.A06) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WorkInfoPojo(id=");
        sbA0k.append(this.A0E);
        sbA0k.append(", state=");
        sbA0k.append(this.A0D);
        sbA0k.append(", output=");
        sbA0k.append(this.A0C);
        sbA0k.append(", initialDelay=");
        sbA0k.append(this.A08);
        sbA0k.append(", intervalDuration=");
        sbA0k.append(this.A09);
        sbA0k.append(", flexDuration=");
        sbA0k.append(this.A07);
        sbA0k.append(", constraints=");
        sbA0k.append(this.A0B);
        sbA0k.append(", runAttemptCount=");
        sbA0k.append(this.A05);
        sbA0k.append(", backoffPolicy=");
        sbA0k.append(1 - this.A03.intValue() != 0 ? "EXPONENTIAL" : "LINEAR");
        sbA0k.append(", backoffDelayDuration=");
        sbA0k.append(this.A01);
        sbA0k.append(", lastEnqueueTime=");
        sbA0k.append(this.A02);
        sbA0k.append(", periodCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", generation=");
        sbA0k.append(this.A04);
        sbA0k.append(", nextScheduleTimeOverride=");
        sbA0k.append(this.A0A);
        sbA0k.append(", stopReason=");
        sbA0k.append(this.A06);
        sbA0k.append(", tags=");
        sbA0k.append(this.A0G);
        sbA0k.append(AnonymousClass000.A00(87));
        return AnonymousClass001.A0a(this.A0F, sbA0k);
    }
}
