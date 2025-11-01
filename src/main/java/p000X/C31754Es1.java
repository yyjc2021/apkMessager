package p000X;

import java.util.List;

/* renamed from: X.Es1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31754Es1 extends C0JW {
    public final int A00;
    public final long A01;
    public final long A02;
    public final Long A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final List A08;

    public C31754Es1(Long l, String str, String str2, String str3, String str4, List list, int i, long j, long j2) {
        C24750yX.A0G(str, 4);
        this.A01 = j;
        this.A03 = l;
        this.A00 = i;
        this.A06 = str;
        this.A04 = str2;
        this.A07 = str3;
        this.A05 = str4;
        this.A08 = list;
        this.A02 = j2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31754Es1) {
                C31754Es1 c31754Es1 = (C31754Es1) obj;
                if (this.A01 != c31754Es1.A01 || !C24750yX.areEqual(this.A03, c31754Es1.A03) || this.A00 != c31754Es1.A00 || !C24750yX.areEqual(this.A06, c31754Es1.A06) || !C24750yX.areEqual(this.A04, c31754Es1.A04) || !C24750yX.areEqual(this.A07, c31754Es1.A07) || !C24750yX.areEqual(this.A05, c31754Es1.A05) || !C24750yX.areEqual(this.A08, c31754Es1.A08) || this.A02 != c31754Es1.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        int iA04 = (((((((AnonymousClass001.A04(this.A06, ((((((int) (j ^ (j >>> 32))) * 31) + AnonymousClass001.A00(this.A03)) * 31) + this.A00) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A08)) * 31;
        long j2 = this.A02;
        return iA04 + ((int) (j2 ^ (j2 >>> 32)));
    }
}
