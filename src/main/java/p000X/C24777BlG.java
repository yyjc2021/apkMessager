package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BlG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24777BlG extends C1H4 {
    public int A00;
    public C0X0 A01;
    public C29X A02;
    public EnumC25925CJx A03;
    public MigColorScheme A04;
    public CharSequence A05;
    public CharSequence A06;
    public String A07;
    public String A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C24057BZe c24057BZeA05 = C25490BxS.A05(c41681s6);
        c24057BZeA05.A2Q(fbUserSessionA0G);
        c24057BZeA05.A2R(this.A04);
        c24057BZeA05.A2T(this.A08);
        c24057BZeA05.A2P(this.A01);
        CharSequence charSequence = this.A05;
        C25490BxS c25490BxS = c24057BZeA05.A01;
        c25490BxS.A0D = charSequence;
        c24057BZeA05.A2S(this.A06);
        c25490BxS.A0L = this.A09;
        c25490BxS.A01 = 0;
        c25490BxS.A00 = this.A00;
        c25490BxS.A0C = null;
        c25490BxS.A09 = null;
        c25490BxS.A08 = this.A03;
        c25490BxS.A07 = null;
        c25490BxS.A0H = null;
        c25490BxS.A0F = null;
        c25490BxS.A0G = this.A07;
        c25490BxS.A0B = null;
        AbstractC49322Fi.A00(c24057BZeA05, this.A02);
        C25490BxS c25490BxS2 = c24057BZeA05.A01;
        c25490BxS2.A05 = null;
        c25490BxS2.A04 = null;
        C25490BxS c25490BxSA2N = c24057BZeA05.A2N();
        C24750yX.A0C(c25490BxSA2N);
        return c25490BxSA2N;
    }
}
