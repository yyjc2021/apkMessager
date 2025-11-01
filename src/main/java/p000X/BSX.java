package p000X;

/* loaded from: classes6.dex */
public final class BSX extends C0JW {

    /* renamed from: $t */
    public final int f1078$t = 0;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public BSX(String str, String str2) {
        this(null, null, null, str, str2, null, null, null);
    }

    public boolean equals(Object obj) {
        if (1 - this.f1078$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BSX)) {
            return false;
        }
        BSX bsx = (BSX) obj;
        return bsx.f1078$t == 1 && C24750yX.areEqual(this.A06, bsx.A06) && C24750yX.areEqual(this.A07, bsx.A07) && C24750yX.areEqual(this.A05, bsx.A05) && C24750yX.areEqual(this.A03, bsx.A03) && C24750yX.areEqual(this.A04, bsx.A04) && C24750yX.areEqual(this.A01, bsx.A01) && C24750yX.areEqual(this.A02, bsx.A02) && C24750yX.areEqual(this.A00, bsx.A00);
    }

    public int hashCode() {
        if (1 - this.f1078$t != 0) {
            return super.hashCode();
        }
        return ((((((((((AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A06)) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A00);
    }

    public BSX(MZ6 mz6, C27321Csb c27321Csb, Long l, String str, String str2, String str3, String str4) {
        C24750yX.A0G(str2, 2);
        this.A04 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A06 = "bloks";
        this.A03 = str4;
        this.A02 = l;
        this.A01 = mz6;
        this.A00 = c27321Csb;
    }

    public BSX(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, String str4, String str5) {
        this.A06 = str;
        this.A07 = str2;
        this.A05 = str3;
        this.A03 = str4;
        this.A04 = str5;
        this.A01 = bool;
        this.A02 = bool2;
        this.A00 = bool3;
    }
}
