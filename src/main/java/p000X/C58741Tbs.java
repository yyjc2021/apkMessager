package p000X;

/* renamed from: X.Tbs */
/* loaded from: classes11.dex */
public final class C58741Tbs implements U6F {
    public final long A00;
    public final long A01;
    public final long A02;
    public final C58449TGk A03;
    public final SZ6 A04;
    public final T8Z A05;
    public final C57301Sko A06;
    public final C57302Skp A07;
    public final C59566TsV A08;
    public final C59749Twk A09;
    public final C57304Skr A0A;
    public final TGU A0B;
    public final UBX A0C;
    public final TMz A0D;
    public final String A0E;

    public C58741Tbs(C58449TGk c58449TGk, SZ6 sz6, T8Z t8z, C57301Sko c57301Sko, C57302Skp c57302Skp, C59566TsV c59566TsV, C59749Twk c59749Twk, C57304Skr c57304Skr, TGU tgu, UBX ubx, TMz tMz, String str, long j, long j2, long j3) {
        this.A0C = ubx;
        this.A01 = j;
        this.A08 = c59566TsV;
        this.A06 = c57301Sko;
        this.A07 = c57302Skp;
        this.A05 = t8z;
        this.A0E = str;
        this.A02 = j2;
        this.A0A = c57304Skr;
        this.A0D = tMz;
        this.A09 = c59749Twk;
        this.A00 = j3;
        this.A0B = tgu;
        this.A03 = c58449TGk;
        this.A04 = sz6;
    }

    public final C58741Tbs A00(C58741Tbs c58741Tbs) {
        if (c58741Tbs == null) {
            return this;
        }
        long jAf4 = c58741Tbs.A0C.Af4();
        long j = c58741Tbs.A01;
        C59566TsV c59566TsV = c58741Tbs.A08;
        C57301Sko c57301Sko = c58741Tbs.A06;
        C57302Skp c57302Skp = c58741Tbs.A07;
        T8Z t8z = c58741Tbs.A05;
        String str = c58741Tbs.A0E;
        long j2 = c58741Tbs.A02;
        C57304Skr c57304Skr = c58741Tbs.A0A;
        TMz tMz = c58741Tbs.A0D;
        C59749Twk c59749Twk = c58741Tbs.A09;
        long j3 = c58741Tbs.A00;
        return TRg.A00(c58741Tbs.A03, c58741Tbs.A04, this, t8z, c57301Sko, c57302Skp, c59566TsV, c59749Twk, c57304Skr, c58741Tbs.A0B, tMz, str, jAf4, j, j2, j3);
    }

    public final boolean A01(C58741Tbs c58741Tbs) {
        if (this != c58741Tbs) {
            long j = this.A01;
            long j2 = c58741Tbs.A01;
            C57306Skt[] c57306SktArr = C58567TSv.A02;
            if (AnonymousClass001.A1O((j > j2 ? 1 : (j == j2 ? 0 : -1))) && C24750yX.areEqual(this.A08, c58741Tbs.A08) && C24750yX.areEqual(this.A06, c58741Tbs.A06) && C24750yX.areEqual(this.A07, c58741Tbs.A07) && C24750yX.areEqual(this.A05, c58741Tbs.A05) && C24750yX.areEqual(this.A0E, c58741Tbs.A0E) && this.A02 == c58741Tbs.A02 && C24750yX.areEqual(this.A0A, c58741Tbs.A0A) && C24750yX.areEqual(this.A0D, c58741Tbs.A0D) && C24750yX.areEqual(this.A09, c58741Tbs.A09)) {
                long j3 = this.A00;
                long j4 = c58741Tbs.A00;
                long j5 = TVs.A01;
                if (j3 == j4) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A02(C58741Tbs c58741Tbs) {
        return C24750yX.areEqual(this.A0C, c58741Tbs.A0C) && C24750yX.areEqual(this.A0B, c58741Tbs.A0B) && C24750yX.areEqual(this.A03, c58741Tbs.A03) && C24750yX.areEqual(this.A04, c58741Tbs.A04);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58741Tbs) {
                C58741Tbs c58741Tbs = (C58741Tbs) obj;
                if (!A01(c58741Tbs) || !A02(c58741Tbs)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        UBX ubx = this.A0C;
        long jAf4 = ubx.Af4();
        long j = TVs.A01;
        int iA01 = C18N.A01(AnonymousClass002.A00(jAf4) * 31, ubx.AYi());
        long j2 = this.A01;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        int iA012 = (AnonymousClass002.A01(j2, iA01) + AnonymousClass001.A03(this.A08)) * 31;
        C57301Sko c57301Sko = this.A06;
        int i = (iA012 + (c57301Sko != null ? c57301Sko.A00 : 0)) * 31;
        C57302Skp c57302Skp = this.A07;
        int iA013 = AnonymousClass002.A01(this.A02, (((((i + (c57302Skp != null ? c57302Skp.A00 : 0)) * 31) + AnonymousClass001.A03(this.A05)) * 31) + C18P.A06(this.A0E)) * 31);
        C57304Skr c57304Skr = this.A0A;
        int iA014 = (((AnonymousClass002.A01(this.A00, (((((iA013 + (c57304Skr != null ? Float.floatToIntBits(c57304Skr.A00) : 0)) * 31) + AnonymousClass001.A03(this.A0D)) * 31) + AnonymousClass001.A03(this.A09)) * 31) + AnonymousClass001.A03(this.A0B)) * 31) + AnonymousClass001.A03(this.A03)) * 31 * 31;
        SZ6 sz6 = this.A04;
        return iA014 + (sz6 != null ? sz6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpanStyle(color=");
        UBX ubx = this.A0C;
        AbstractC56225RyY.A18(ubx.Af4(), sbA0k);
        sbA0k.append(", brush=");
        sbA0k.append((Object) null);
        sbA0k.append(", alpha=");
        sbA0k.append(ubx.AYi());
        sbA0k.append(", fontSize=");
        AbstractC56225RyY.A19(this.A01, sbA0k);
        sbA0k.append(", fontWeight=");
        sbA0k.append(this.A08);
        sbA0k.append(", fontStyle=");
        sbA0k.append(this.A06);
        sbA0k.append(", fontSynthesis=");
        sbA0k.append(this.A07);
        sbA0k.append(", fontFamily=");
        sbA0k.append(this.A05);
        sbA0k.append(", fontFeatureSettings=");
        sbA0k.append(this.A0E);
        sbA0k.append(", letterSpacing=");
        AbstractC56225RyY.A19(this.A02, sbA0k);
        sbA0k.append(", baselineShift=");
        sbA0k.append(this.A0A);
        sbA0k.append(", textGeometricTransform=");
        sbA0k.append(this.A0D);
        sbA0k.append(", localeList=");
        sbA0k.append(this.A09);
        sbA0k.append(", background=");
        AbstractC56225RyY.A18(this.A00, sbA0k);
        sbA0k.append(", textDecoration=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shadow=");
        sbA0k.append(this.A03);
        sbA0k.append(", platformStyle=");
        sbA0k.append((Object) null);
        sbA0k.append(", drawStyle=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
