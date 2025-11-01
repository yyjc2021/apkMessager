package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bju */
/* loaded from: classes6.dex */
public final class C24693Bju extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public ImmutableList A02;
    public ImmutableList A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        HTD htd = (HTD) C272118f.A01(67301);
        C51982Sb c51982Sb = new C51982Sb(null, null, new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), 1, Integer.MIN_VALUE, false, false);
        C41681s6 c41681s6 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C25631Bzj c25631Bzj = new C25631Bzj();
        c25631Bzj.A00 = this.A00;
        c25631Bzj.A06 = this.A06;
        c25631Bzj.A05 = this.A05;
        c25631Bzj.A04 = this.A04;
        c25631Bzj.A03 = this.A03;
        c25631Bzj.A02 = this.A02;
        c25631Bzj.A01 = this.A01;
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0L = c25631Bzj;
        c2SdA05.A02.set(0);
        c2SdA05.A2a(true);
        c2SdA05.A1C(htd.A05());
        c2sv.A0d = false;
        c2SdA05.A2Y(c51982Sb);
        c2SdA05.A2V(AbstractC165607oQ.A0b(new C29707Dx0(45, c479229a, this)));
        return c2SdA05.A2N();
    }
}
