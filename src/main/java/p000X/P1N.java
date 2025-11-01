package p000X;

/* loaded from: classes10.dex */
public final class P1N extends C0JW {

    /* renamed from: $t */
    public final int f3112$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P1N(int i) {
        this((C51760P0w) null, EnumC52199Pfh.A08, (Integer) null, (Integer) null, (Integer) null, (Integer) null);
        this.f3112$t = i;
        this.f3112$t = 0;
    }

    public boolean equals(Object obj) {
        switch (this.f3112$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1N)) {
                    return false;
                }
                P1N p1n = (P1N) obj;
                return p1n.f3112$t == 0 && C24750yX.areEqual(this.A03, p1n.A03) && C24750yX.areEqual(this.A00, p1n.A00) && C24750yX.areEqual(this.A02, p1n.A02) && C24750yX.areEqual(this.A01, p1n.A01) && C24750yX.areEqual(this.A04, p1n.A04) && this.A05 == p1n.A05;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1N)) {
                    return false;
                }
                P1N p1n2 = (P1N) obj;
                return p1n2.f3112$t == 1 && C24750yX.areEqual(this.A05, p1n2.A05) && C24750yX.areEqual(this.A00, p1n2.A00) && C24750yX.areEqual(this.A02, p1n2.A02) && C24750yX.areEqual(this.A01, p1n2.A01) && C24750yX.areEqual(this.A04, p1n2.A04) && C24750yX.areEqual(this.A03, p1n2.A03);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f3112$t) {
            case 0:
                return C18N.A07(this.A05, ((((((((AnonymousClass001.A00(this.A03) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A04)) * 31);
            case 1:
                return (((((((((AnonymousClass001.A00(this.A05) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A03);
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public P1N(Integer num, Integer num2, Integer num3, Integer num4, int i) {
        Integer num5 = num4;
        Integer num6 = num3;
        Integer num7 = num2;
        Integer num8 = num;
        this.f3112$t = 0;
        this((C51760P0w) null, EnumC52199Pfh.A08, (i & 1) != 0 ? null : num8, (i & 2) != 0 ? null : num7, (i & 4) != 0 ? null : num6, (i & 8) != 0 ? null : num5);
    }

    public P1N(C81653qe c81653qe, C81653qe c81653qe2, Integer num, Integer num2, Integer num3, Integer num4) {
        this.f3112$t = 1;
        this.A05 = num;
        this.A00 = num2;
        this.A02 = num3;
        this.A01 = num4;
        this.A04 = c81653qe;
        this.A03 = c81653qe2;
    }

    public P1N(C51760P0w c51760P0w, EnumC52199Pfh enumC52199Pfh, Integer num, Integer num2, Integer num3, Integer num4) {
        this.f3112$t = 0;
        this.A03 = num;
        this.A00 = num2;
        this.A02 = num3;
        this.A01 = num4;
        this.A04 = c51760P0w;
        this.A05 = enumC52199Pfh;
    }
}
