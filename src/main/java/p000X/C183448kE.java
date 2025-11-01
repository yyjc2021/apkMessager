package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8kE */
/* loaded from: classes5.dex */
public final class C183448kE extends C1H4 {
    public final FbUserSession A00;
    public final C1GB A01;
    public final InterfaceC187048r6 A02;
    public final EnumC179498c9 A03;
    public final C181488gO A04;
    public final C169397vs A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public C183448kE(FbUserSession fbUserSession, C1GB c1gb, InterfaceC187048r6 interfaceC187048r6, EnumC179498c9 enumC179498c9, C181488gO c181488gO, C169397vs c169397vs, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1gb, 2);
        this.A00 = fbUserSession;
        this.A01 = c1gb;
        this.A02 = interfaceC187048r6;
        this.A04 = c181488gO;
        this.A07 = z;
        this.A03 = enumC179498c9;
        this.A0A = z2;
        this.A0B = z3;
        this.A08 = z4;
        this.A09 = z5;
        this.A06 = z6;
        this.A0C = z7;
        this.A0D = z8;
        this.A05 = c169397vs;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002c  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C27791Ba.A00(AbstractC480329m.A00(c479229a), 68319);
        C273418w c273418wA002 = C27791Ba.A00(AbstractC480329m.A00(c479229a), 67528);
        C181488gO c181488gO = this.A04;
        if (!this.A07) {
            z = C8ZE.A01(c181488gO.A0F);
        }
        EnumC179518cB enumC179518cBA00 = AbstractC179508cA.A00(z, C8ZE.A00(c181488gO.A0F));
        C65w c65wA05 = C1289865v.A05(c479229a.A06);
        c65wA05.A2Q(this.A00);
        c65wA05.A2R(this.A01);
        c65wA05.A2P(this.A02.BJE());
        boolean z2 = this.A06;
        C1289865v c1289865v = c65wA05.A01;
        c1289865v.A07 = z2;
        c1289865v.A05 = this.A0C ? ((C179528cC) c273418wA00.A00.get()).A00(enumC179518cBA00, this.A03, c181488gO.A0a, this.A0A, this.A0B, this.A08, this.A09) : null;
        c1289865v.A06 = this.A0D ? ((C96J) C273418w.A0D(c273418wA002)).A00(enumC179518cBA00, this.A03, c181488gO.A0a, this.A0A, this.A0B, this.A08, this.A09) : null;
        C169397vs c169397vs = this.A05;
        if (c169397vs != null) {
            c1289865v.A00 = c169397vs.A00;
            c1289865v.A01 = c169397vs.A01;
        }
        return c65wA05.A2N();
    }
}
