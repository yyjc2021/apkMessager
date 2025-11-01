package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.55u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1081255u extends AbstractC64982wv {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C99824lL A04;
    public InterfaceC39441nf A05;
    public InterfaceC39441nf A06;
    public GraphQlQueryParamSet A07;
    public Class A08;
    public Class A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;

    @Override // p000X.AbstractC64982wv
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public C1081455w A00() {
        String str = super.A05;
        String str2 = super.A04;
        long j = super.A03;
        long j2 = super.A02;
        int i = super.A00;
        int i2 = super.A01;
        Class cls = this.A08;
        GraphQlQueryParamSet graphQlQueryParamSet = this.A07;
        InterfaceC39441nf interfaceC39441nf = this.A06;
        InterfaceC39441nf interfaceC39441nf2 = this.A05;
        C99824lL c99824lL = this.A04;
        Class cls2 = this.A09;
        int i3 = this.A01;
        long j3 = this.A03;
        boolean z = this.A0F;
        boolean z2 = this.A0G;
        int i4 = this.A00;
        return new C1081455w(c99824lL, interfaceC39441nf, interfaceC39441nf2, graphQlQueryParamSet, cls, cls2, str, str2, this.A0C, this.A0D, this.A0B, this.A0A, this.A0E, i, i2, i3, i4, j, j2, j3, this.A02, z, z2);
    }

    public void A02(C99824lL c99824lL) {
        this.A04 = c99824lL;
        C84803wu c84803wu = (C84803wu) c99824lL.A0N;
        this.A08 = c84803wu.getClass();
        this.A07 = ((C84783ws) c84803wu).A00;
        this.A06 = ((AbstractC62142rk) c99824lL).A01;
        this.A05 = ((AbstractC62142rk) c99824lL).A00;
        this.A09 = c84803wu.A05;
        this.A01 = c84803wu.A02;
        this.A03 = c84803wu.A03;
        this.A00 = c84803wu.A01;
        this.A0C = c84803wu.A08;
        this.A0D = c84803wu.A00;
        this.A02 = c84803wu.A0C;
        this.A0A = c84803wu.A07;
        String str = c84803wu.A06;
        if (str == null) {
            str = "";
        }
        this.A0B = str;
        this.A0F = c84803wu.A0B;
        this.A0G = c84803wu.A0A;
        this.A0E = c99824lL.A0B;
    }
}
