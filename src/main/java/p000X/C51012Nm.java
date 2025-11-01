package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51012Nm extends C0JW {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final C21j A04;
    public final EnumC79923nS A05;
    public final String A06;
    public final Long A07;

    @NeverInline
    public C51012Nm(C21j c21j, EnumC79923nS enumC79923nS, Long l, String str, long j, long j2, long j3, long j4) {
        this.A01 = j;
        this.A04 = c21j;
        this.A05 = enumC79923nS;
        this.A06 = str;
        this.A07 = l;
        this.A00 = j2;
        this.A02 = j3;
        this.A03 = j4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51012Nm) {
                C51012Nm c51012Nm = (C51012Nm) obj;
                if (this.A01 != c51012Nm.A01 || this.A04 != c51012Nm.A04 || this.A05 != c51012Nm.A05 || !C24750yX.areEqual(this.A06, c51012Nm.A06) || !C24750yX.areEqual(this.A07, c51012Nm.A07) || this.A00 != c51012Nm.A00 || this.A02 != c51012Nm.A02 || this.A03 != c51012Nm.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        int iA03 = (AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, ((int) (j ^ (j >>> 32))) * 31)) + C18P.A05(this.A06)) * 31;
        Long l = this.A07;
        int iA01 = AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A00, (iA03 + (l != null ? l.hashCode() : 0)) * 31));
        long j2 = this.A03;
        return iA01 + ((int) (j2 ^ (j2 >>> 32)));
    }
}
