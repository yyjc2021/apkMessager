package p000X;

/* renamed from: X.1wy */
/* loaded from: classes2.dex */
public final class C44241wy extends C0JW {
    public static final C44241wy A0F = new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, false);
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final AnonymousClass050 A04;
    public final InterfaceC78173k9 A05;
    public final InterfaceC78163k8 A06;
    public final EnumC44251wz A07;
    public final Boolean A08;
    public final Integer A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C44241wy(AnonymousClass050 anonymousClass050, InterfaceC78173k9 interfaceC78173k9, InterfaceC78163k8 interfaceC78163k8, EnumC44251wz enumC44251wz, Boolean bool, Integer num, float f, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(enumC44251wz, 14);
        this.A04 = anonymousClass050;
        this.A0B = z;
        this.A06 = interfaceC78163k8;
        this.A0A = z2;
        this.A0D = z3;
        this.A0C = z4;
        this.A01 = i;
        this.A09 = num;
        this.A05 = interfaceC78173k9;
        this.A00 = f;
        this.A08 = bool;
        this.A0E = z5;
        this.A07 = enumC44251wz;
        this.A02 = i2;
        this.A03 = i3;
        if (num != null && num.intValue() <= 0) {
            throw AnonymousClass002.A05(num, "Estimated viewport count must be > 0: ", AnonymousClass001.A0k());
        }
        if (f < 0.0f) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0U("range ratio has to be bigger or equal to 0: ", f));
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C44241wy) {
                C44241wy c44241wy = (C44241wy) obj;
                if (!C24750yX.areEqual(this.A04, c44241wy.A04) || this.A0B != c44241wy.A0B || !C24750yX.areEqual(this.A06, c44241wy.A06) || this.A0A != c44241wy.A0A || this.A0D != c44241wy.A0D || this.A0C != c44241wy.A0C || this.A01 != c44241wy.A01 || !C24750yX.areEqual(this.A09, c44241wy.A09) || !C24750yX.areEqual(this.A05, c44241wy.A05) || Float.compare(this.A00, c44241wy.A00) != 0 || !C24750yX.areEqual(this.A08, c44241wy.A08) || this.A0E != c44241wy.A0E || this.A07 != c44241wy.A07 || this.A02 != c44241wy.A02 || this.A03 != c44241wy.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C18N.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass001.A00(this.A04) * 31, this.A0B) + AnonymousClass001.A00(this.A06)) * 31, this.A0A), this.A0D), this.A0C) + this.A01) * 31 * 31) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A00);
        Boolean bool = this.A08;
        return ((AnonymousClass002.A03(this.A07, AbstractC56782gY.A01((iA01 + (bool != null ? bool.hashCode() : 0)) * 31, this.A0E)) + this.A02) * 31) + this.A03;
    }

    public C44241wy() {
        this(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, false);
    }
}
