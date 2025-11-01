package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.55w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1081455w extends AbstractC1081355v {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final InterfaceC39441nf A04;
    public final InterfaceC39441nf A05;
    public final GraphQlQueryParamSet A06;
    public final Class A07;
    public final Class A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final C99824lL A0G;

    public C1081455w(C99824lL c99824lL, InterfaceC39441nf interfaceC39441nf, InterfaceC39441nf interfaceC39441nf2, GraphQlQueryParamSet graphQlQueryParamSet, Class cls, Class cls2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, int i4, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        super(str, str2, i, i2, j, j2);
        this.A07 = cls;
        this.A06 = graphQlQueryParamSet;
        this.A05 = interfaceC39441nf;
        this.A04 = interfaceC39441nf2;
        this.A0G = c99824lL;
        this.A08 = cls2;
        this.A01 = i3;
        this.A03 = j3;
        this.A0E = z;
        this.A0F = z2;
        this.A00 = i4;
        this.A0B = str3;
        this.A0C = str4;
        this.A0A = str5;
        this.A02 = j4;
        this.A09 = str6;
        this.A0D = str7;
    }

    public C99824lL A01() {
        C99824lL c99824lL = this.A0G;
        if (c99824lL != null) {
            return c99824lL;
        }
        Class cls = this.A08;
        int i = this.A01;
        long j = this.A03;
        boolean z = this.A0E;
        boolean z2 = this.A0F;
        int i2 = this.A00;
        C84803wu c84803wu = new C84803wu(cls, this.A0B, this.A0A, this.A0C, this.A09, i, i2, j, this.A02, z, z2);
        c84803wu.A03(this.A06);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        c99824lL2.A0A(this.A05);
        c99824lL2.A09(this.A04);
        c99824lL2.A0B = this.A0D;
        return c99824lL2;
    }

    public C1081455w A02() {
        String str = super.A05;
        String str2 = super.A04;
        long j = super.A03;
        long j2 = super.A02;
        int i = super.A00;
        int i2 = super.A01;
        Class cls = this.A07;
        GraphQlQueryParamSet graphQlQueryParamSet = this.A06;
        InterfaceC39441nf interfaceC39441nf = this.A05;
        InterfaceC39441nf interfaceC39441nf2 = this.A04;
        Class cls2 = this.A08;
        int i3 = this.A01;
        long j3 = this.A03;
        int i4 = this.A00;
        String str3 = this.A0B;
        String str4 = this.A0C;
        long j4 = this.A02;
        return new C1081455w(null, interfaceC39441nf, interfaceC39441nf2, graphQlQueryParamSet, cls, cls2, str, str2, str3, str4, this.A0A, this.A09, this.A0D, i + 1, i2, i3, i4, j, j2, j3, j4, this.A0E, this.A0F);
    }
}
