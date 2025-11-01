package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bd8 */
/* loaded from: classes6.dex */
public final class C24273Bd8 extends C1H4 {
    public FbUserSession A00;
    public C5X A01;
    public String A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C59F c59f = new C59F();
        c59f.A08 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
        c59f.A01 = 3;
        C59H c59hACS = c59f.ACS();
        C41681s6 c41681s6 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C25632Bzk c25632Bzk = new C25632Bzk();
        c25632Bzk.A01 = this.A00;
        c25632Bzk.A03 = this.A02;
        c25632Bzk.A00 = 3;
        c25632Bzk.A02 = this.A01;
        c2SdA05.A2W(c25632Bzk);
        c2SdA05.A2a(true);
        C2SV c2sv = c2SdA05.A01;
        c2sv.A0d = false;
        c2SdA05.A2Y(c59hACS);
        c2sv.A0O = new DJW();
        c2SdA05.A2V(AbstractC165607oQ.A0b(new C29707Dx0(43, c479229a, this)));
        c2SdA05.A0M();
        return c2SdA05.A2N();
    }
}
